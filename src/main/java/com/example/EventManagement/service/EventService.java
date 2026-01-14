package com.example.EventManagement.service;

import com.example.EventManagement.entity.Event;
import com.example.EventManagement.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository repository;
    private final EmailTriggerService emailTrigger;

    public Event create(Event event) {
        Event saved = repository.save(event);
        emailTrigger.eventCreated(saved);
        return saved;
    }

    public Event update(Event event) {
        Event updated = repository.save(event);
        emailTrigger.eventUpdated(updated);
        return updated;
    }

    public void delete(Event event) {
        repository.delete(event);
        emailTrigger.eventCancelled(event);
    }
}