package com.example.EventManagement.service;

import com.example.EventManagement.entity.Event;
import com.example.EventManagement.entity.Registration;
import com.example.EventManagement.repository.EventRepository;
import com.example.EventManagement.repository.RegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final EmailTriggerService emailTriggerService;

    // REGISTER
    public Registration register(Integer eventId, String email) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        Registration registration = new Registration();
        registration.setEmailId(email);
        registration.setEvent(event);

        Registration saved = registrationRepository.save(registration);

        emailTriggerService.sendRegistrationEmail(
                email,
                event.getTitle()
        );

        return saved;
    }

    // UNREGISTER
    public void unregister(Integer eventId, String email) {
        registrationRepository.deleteByEvent_EventIdAndEmailId(eventId, email);
    }

    // CHECK-IN
    public void checkIn(Integer eventId, String email) {
        Registration reg = registrationRepository.findByEvent_EventId(eventId)
                .stream()
                .filter(r -> r.getEmailId().equals(email))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Registration not found"));

        reg.setCheckedIn(true);
        registrationRepository.save(reg);
    }

    // VIEW REGISTRATIONS
    public List<Registration> getEventRegistrations(Integer eventId) {
        return registrationRepository.findByEvent_EventId(eventId);
    }
}
