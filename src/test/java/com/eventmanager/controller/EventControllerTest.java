package com.eventmanager.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testCreateEvent_Success() throws Exception {
        String eventJson = "{\"title\":\"Tech Conference\",\"description\":\"A full-day conference on modern tech\",\"location\":\"Chennai Convention Centre\",\"date\":\"2025-09-12\",\"time\":\"10:00:00\"}";

        mockMvc.perform(post("/api/events")
                .contentType(MediaType.APPLICATION_JSON)
                .content(eventJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("Tech Conference"))
                .andExpect(jsonPath("$.location").value("Chennai Convention Centre"))
                .andExpect(jsonPath("$.date").value("2025-09-12"))
                .andExpect(jsonPath("$.time").value("10:00:00"));
    }

    @Test
    public void testCreateEvent_ValidationFailure() throws Exception {
        String invalidJson = "{\"description\":\"Missing title and date and time\"}";

        mockMvc.perform(post("/api/events")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.fieldErrors.title").exists())
                .andExpect(jsonPath("$.fieldErrors.date").exists())
                .andExpect(jsonPath("$.fieldErrors.time").exists());
    }

    @Test
    public void testGetEventById_NotFound() throws Exception {
        mockMvc.perform(get("/api/events/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Event not found"));
    }
}
