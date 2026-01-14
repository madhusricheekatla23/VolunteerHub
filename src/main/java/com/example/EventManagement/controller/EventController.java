package com.example.EventManagement.controller;

import com.example.EventManagement.entity.Event;
import com.example.EventManagement.entity.AuthToken;
import com.example.EventManagement.service.EventService;
import com.example.EventManagement.service.SessionService;
import com.example.EventManagement.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;
    private final SessionService sessionService;
    private final EmailService emailService;

    // ---------------- CREATE EVENT ----------------
    @PostMapping("/create")
    public Event createEvent(@RequestHeader("token") String token,
                             @RequestBody Event event) {

        AuthToken organizer = sessionService.validateOrganizer(token);

        Event createdEvent = eventService.create(event, organizer);

        // 🔔 AUTO EMAIL
        emailService.sendEventCreatedMail(
                organizer.getEmail(),
                createdEvent
        );

        return createdEvent;
    }

    // ---------------- UPDATE EVENT ----------------
    @PutMapping("/update/{id}")
    public Event updateEvent(@PathVariable Integer id,
                             @RequestHeader("token") String token,
                             @RequestBody Event event) {

        AuthToken organizer = sessionService.validateOrganizer(token);

        Event updatedEvent = eventService.update(id, event, organizer);

        // 🔔 AUTO EMAIL
        emailService.sendEventUpdatedMail(
                organizer.getEmail(),
                updatedEvent
        );

        return updatedEvent;
    }

    // ---------------- DELETE EVENT ----------------
    @DeleteMapping("/delete/{id}")
    public void deleteEvent(@PathVariable Integer id,
                            @RequestHeader("token") String token) {

        AuthToken organizer = sessionService.validateOrganizer(token);

        Event deletedEvent = eventService.getEventById(id);

        eventService.delete(id, organizer);

        // 🔔 AUTO EMAIL
        emailService.sendEventDeletedMail(
                organizer.getEmail(),
                deletedEvent
        );
    }

    // ---------------- VIEW EVENTS ----------------
    @GetMapping("/upcoming")
    public List<Event> upcomingEvents() {
        return eventService.upcomingEvents();
    }

    @GetMapping("/ongoing")
    public List<Event> ongoingEvents() {
        return eventService.ongoingEvents();
    }
}
