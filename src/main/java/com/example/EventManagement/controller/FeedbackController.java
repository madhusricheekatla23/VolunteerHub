package com.example.EventManagement.controller;

import com.example.EventManagement.entity.Feedback;
import com.example.EventManagement.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feedback")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    @PostMapping
    public Feedback submit(@RequestBody Feedback feedback) {
        return feedbackService.submit(feedback);
    }
}