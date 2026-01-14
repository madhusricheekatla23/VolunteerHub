package com.example.EventManagement.service;

import com.example.EventManagement.entity.AuthToken;
import com.example.EventManagement.repository.AuthTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final AuthTokenRepository authTokenRepository;

    // ================= COMMON TOKEN VALIDATION =================
    public AuthToken validateToken(String token) {

        if (token == null || token.trim().isEmpty()) {
            throw new RuntimeException("Token missing in request header");
        }

        // ✅ SUPPORT: "Bearer xxxxx"
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        return authTokenRepository.findByToken(token.trim())
                .orElseThrow(() -> new RuntimeException("Invalid token"));
    }

    // ================= USER =================
    public AuthToken validateUser(String token) {
        AuthToken auth = validateToken(token);
        if (!"USER".equalsIgnoreCase(auth.getRole())) {
            throw new RuntimeException("Access denied: USER only");
        }
        return auth;
    }

    // ================= ORGANIZER =================
    public AuthToken validateOrganizer(String token) {
        AuthToken auth = validateToken(token);
        if (!"ORGANIZER".equalsIgnoreCase(auth.getRole())) {
            throw new RuntimeException("Access denied: ORGANIZER only");
        }
        return auth;
    }

    // ================= VOLUNTEER =================
    public AuthToken validateVolunteer(String token) {
        AuthToken auth = validateToken(token);
        if (!"VOLUNTEER".equalsIgnoreCase(auth.getRole())) {
            throw new RuntimeException("Access denied: VOLUNTEER only");
        }
        return auth;
    }
}