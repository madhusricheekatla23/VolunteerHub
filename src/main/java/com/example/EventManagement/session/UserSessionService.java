package com.example.EventManagement.session;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserSessionService {

    private final Map<String, String> sessionRoleMap = new HashMap<>();
    private final Map<String, String> sessionEmailMap = new HashMap<>();

    public void createSession(String sessionId, String email, String role) {
        sessionRoleMap.put(sessionId, role);
        sessionEmailMap.put(sessionId, email);
    }

    public String validateOrganizer(String sessionId) {
        if (!"ORGANIZER".equals(sessionRoleMap.get(sessionId)))
            throw new RuntimeException("Organizer access only");
        return sessionEmailMap.get(sessionId);
    }

    public String validateParticipant(String sessionId) {
        if (!"PARTICIPANT".equals(sessionRoleMap.get(sessionId)))
            throw new RuntimeException("Participant access only");
        return sessionEmailMap.get(sessionId);
    }
}