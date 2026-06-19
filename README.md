# EventManagerPro – Event Management System

Spring Boot Capstone Project (Assessment 3). Manages **Events** using JPA, Spring Web, Spring Validation, and ModelMapper.

## 🏗️ Tech Stack

- Java 17+, Spring Boot 3.2.5
- Spring Web, Spring Data JPA, Spring Validation
- ModelMapper (for DTO mapping)
- H2 in-memory database
- Maven

---

## 📁 Project Structure

```
com.eventmanager
├── EventManagerProApplication.java
├── controller
│   └── EventController.java
├── dto
│   ├── EventRequestDTO.java
│   └── EventResponseDTO.java
├── entity
│   └── Event.java
├── exception
│   └── GlobalExceptionHandler.java
├── mapper
│   └── EventMapper.java
├── repository
│   └── EventRepository.java
└── service
    ├── EventService.java
    └── EventServiceImpl.java
```

---

## ▶️ How to Run

```bash
mvn spring-boot:run
```

App starts on `http://localhost:8080`. H2 console is available at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:eventmanager`, user `sa`, no password).

---

## 📡 API Endpoints

### 1. Create Event (POST)
- **URL**: `http://localhost:8080/api/events`
- **Method**: `POST`
- **Body (raw/JSON)**:
```json
{
  "title": "Tech Conference",
  "description": "A full-day conference on modern tech",
  "location": "Chennai Convention Centre",
  "date": "2025-09-12",
  "time": "10:00:00"
}
```

### 2. Get Event by ID (GET)
- **URL**: `http://localhost:8080/api/events/1`
- **Method**: `GET`

### 3. Get All Events (GET)
- **URL**: `http://localhost:8080/api/events`
- **Method**: `GET`

### 4. Update Event (PUT)
- **URL**: `http://localhost:8080/api/events/1`
- **Method**: `PUT`
- **Body (raw/JSON)**:
```json
{
  "title": "Tech Conference 2025",
  "description": "Updated conference agenda",
  "location": "Chennai Hall B",
  "date": "2025-09-13",
  "time": "11:00:00"
}
```

### 5. Delete Event (DELETE)
- **URL**: `http://localhost:8080/api/events/1`
- **Method**: `DELETE`

---

## ⚠️ Error Handler Responses
Validation errors and non-existent resource requests are handled centrally in `GlobalExceptionHandler.java` and return standardized responses:

- **404 Not Found** (e.g. `GET /api/events/999`)
- **400 Bad Request** (e.g. `POST /api/events` with a blank title)
