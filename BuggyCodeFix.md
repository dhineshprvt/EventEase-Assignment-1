# Part 2 – Buggy Code Debugging (10 Marks)

## Original buggy code

```java
public class EventServiceImpl implements EventService {

    @Autowired
    private EventRepository eventRepo;

    @Override
    public Event createEvent(Event event) {
        if(event.getTitle().length() < 0) {
            throw new RuntimeException("Invalid title");
        }
        return eventRepo.save(event);
    }
}
```

## Bugs identified

1. **Dead/incorrect validation logic** — `String.length()` can never return a negative
   number, so `length() < 0` is always `false`. The validation never actually runs.
   The real intent was almost certainly "reject an empty or missing title."

2. **No null check** — if `event` or `event.getTitle()` is `null`, calling
   `.length()` throws an unhandled `NullPointerException` instead of a meaningful error.

3. **No `@Service` annotation** — the class implements `EventService` but is never
   registered as a Spring bean, so `@Autowired` injection of `EventServiceImpl`
   anywhere else in the app would fail at startup.

4. **Generic `RuntimeException`** — throwing a plain `RuntimeException` gives the
   global handler nothing specific to catch, so the client gets a generic 500
   error instead of a clean, intentional 400 Bad Request.

5. **Operating on the raw `Event` entity instead of a DTO** — accepting/returning
   the JPA entity directly in the service signature bypasses `@Valid` bean
   validation entirely (no `@NotBlank`, `@Size`, etc. can run) and risks leaking
   internal persistence fields (like the `registrations` list) in API responses.

6. **No constructor injection** — field injection (`@Autowired private EventRepository`)
   works but makes the class harder to unit test (can't pass a mock repository
   through a constructor) and hides the dependency from anyone reading the class header.

## Corrected version

```java
@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    @Autowired
    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public EventResponseDTO createEvent(EventRequestDTO dto) {
        // FIX #1 + #2: replaced the impossible length() < 0 check with a proper
        // blank/null-safe check using Spring's StringUtils.hasText(). This also
        // protects against a NullPointerException if the title was never set.
        if (!StringUtils.hasText(dto.getTitle())) {
            throw new IllegalArgumentException("Invalid title: title cannot be blank");
        }

        // FIX #5: build the entity from a validated DTO instead of trusting a raw
        // entity passed in from the controller. @Valid on the controller's
        // @RequestBody already runs @NotBlank/@Size checks before we even get here.
        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDate(dto.getDate());
        event.setLocation(dto.getLocation());

        Event saved = eventRepository.save(event);

        // FIX #5 (response side): return a DTO, never the raw entity, so internal
        // fields (like the registrations list) are never exposed over the API.
        return toResponseDTO(saved);
    }

    // ... getEventById / getAllEvents / toResponseDTO omitted here, see
    // src/main/java/com/eventmanager/service/EventServiceImpl.java for the full file
}
```

## Why each fix matters

| # | Bug | Fix | Why |
|---|-----|-----|-----|
| 1 | `length() < 0` never true | `!StringUtils.hasText(title)` | Actually rejects blank/whitespace-only titles |
| 2 | NPE risk on null title | `hasText()` is null-safe | Avoids crashing with an unhandled NPE |
| 3 | Missing `@Service` | Added `@Service` | Makes the class a discoverable Spring bean |
| 4 | Generic `RuntimeException` | `IllegalArgumentException`, caught by `@ControllerAdvice` | Client gets a clean `400 Bad Request` with a clear message instead of a `500` |
| 5 | Entity exposed directly | Introduced `EventRequestDTO` / `EventResponseDTO` | Enables `@Valid` bean validation and prevents leaking JPA internals |
| 6 | Field injection | Constructor injection | Easier to unit test, dependency is explicit |

The fully corrected, integrated version (with all CRUD methods) lives at
src/main/java/com/eventmanager/service/EventServiceImpl.java in this project.
