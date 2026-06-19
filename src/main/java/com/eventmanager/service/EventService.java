package com.eventmanager.service;

import com.eventmanager.dto.EventRequestDTO;
import com.eventmanager.dto.EventResponseDTO;
import java.util.List;

public interface EventService {
    EventResponseDTO createEvent(EventRequestDTO dto);
    EventResponseDTO getEventById(Long id);
    List<EventResponseDTO> getAllEvents();
    EventResponseDTO updateEvent(Long id, EventRequestDTO dto);
    void deleteEvent(Long id);
}
