package com.example.EventManagement.DTO;

import lombok.Data;

@Data
public class LoginRequest {
    private String emailId;
    private String password;
}