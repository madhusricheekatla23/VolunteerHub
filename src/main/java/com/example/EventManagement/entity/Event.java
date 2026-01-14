package com.example.EventManagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "event_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer eventId;

    private String title;                 // ✔ getTitle()
    private String description;
    private String address;
    private String city;

    private LocalDate startDate;
    private LocalDate endDate;

    private Integer maximumAllowedRegistrations;
    private Boolean registrationAllowed;

    private String organizerEmail;        // ✔ getOrganizerEmail()

    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
}