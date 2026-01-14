package com.example.EventManagement.service;

import com.example.EventManagement.entity.Feedback;
import com.example.EventManagement.repository.FeedbackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final EmailTriggerService emailTriggerService;

    public Feedback submit(Feedback feedback) {

        Feedback saved = feedbackRepository.save(feedback);

        emailTriggerService.sendFeedbackThanksEmail(
                saved.getEmailId(),
                saved.getEvent().getTitle()
        );

        return saved;
    }
}
