package com.eventmanager.service;

import com.eventmanager.dto.EventRequestDTO;
import com.eventmanager.dto.EventResponseDTO;
import com.eventmanager.entity.Event;
import com.eventmanager.repository.EventRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventServiceImpl implements EventService {
    
    @Autowired
    private EventRepository repo;

    @Autowired
    private ModelMapper mapper;

    @Override
    public EventResponseDTO createEvent(EventRequestDTO dto) {
        Event event = mapper.map(dto, Event.class);
        Event saved = repo.save(event);
        return mapper.map(saved, EventResponseDTO.class);
    }

    @Override
    public EventResponseDTO getEventById(Long id) {
        Event event = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return mapper.map(event, EventResponseDTO.class);
    }

    @Override
    public List<EventResponseDTO> getAllEvents() {
        return repo.findAll()
                .stream()
                .map(event -> mapper.map(event, EventResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public EventResponseDTO updateEvent(Long id, EventRequestDTO dto) {
        Event existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        mapper.map(dto, existing);
        Event updated = repo.save(existing);
        return mapper.map(updated, EventResponseDTO.class);
    }

    @Override
    public void deleteEvent(Long id) {
        repo.deleteById(id);
    }
}
