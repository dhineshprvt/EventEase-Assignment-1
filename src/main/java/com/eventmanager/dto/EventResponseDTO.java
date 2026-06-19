package com.eventmanager.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class EventResponseDTO {

    private Long id;
    private String title;
    private String description;
    private String location;
    private LocalDate date;
    private LocalTime time;

    public EventResponseDTO() {
    }

    public EventResponseDTO(Long id, String title, String description, String location, LocalDate date, LocalTime time) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.date = date;
        this.time = time;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }
}
