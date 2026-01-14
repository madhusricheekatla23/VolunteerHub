package com.example.EventManagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "registrations",
        uniqueConstraints = @UniqueConstraint(columnNames = {"eventId","emailId"}))
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer eventId;
    private String emailId;

    private boolean checkIn;
    private String status;

    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
}