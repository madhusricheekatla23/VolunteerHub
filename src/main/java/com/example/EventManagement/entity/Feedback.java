package com.example.EventManagement.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "feedback")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer feedbackId;

    private String emailId;        // ✔ getEmailId()

    private String message;
    private Integer rating;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;           // ✔ getEvent()
}