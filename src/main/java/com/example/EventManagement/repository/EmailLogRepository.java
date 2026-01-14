package com.example.EventManagement.repository;

import com.example.EventManagement.model.EmailLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailLogRepository extends JpaRepository<EmailLog, Integer> {
}
