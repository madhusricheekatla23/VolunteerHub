package com.example.EventManagement.service;

import com.example.EventManagement.entity.Event;
import com.example.EventManagement.entity.Registration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailTriggerService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendFeedbackThanksEmail(Registration registration) {

        Event event = registration.getEvent();

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(registration.getEmailId());
        message.setSubject("Thank You for Attending " + event.getTitle());
        message.setText(
                "Hello,\n\n" +
                        "Thank you for attending the event: " + event.getTitle() + ".\n" +
                        "We appreciate your time and would love to hear your feedback.\n\n" +
                        "Regards,\n" +
                        "Event Management Team"
        );

        mailSender.send(message);
    }
}