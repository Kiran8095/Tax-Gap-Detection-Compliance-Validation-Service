package com.taxapp.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.taxapp.entity.AuditLog;
import com.taxapp.repository.AuditLogRepository;

import net.minidev.json.JSONObject;

@Service
public class AuditService {
    private final AuditLogRepository auditRepo;
    private final ObjectMapper objectMapper;

    public AuditService(AuditLogRepository auditRepo, ObjectMapper objectMapper) {
        this.auditRepo = auditRepo;
        this.objectMapper = objectMapper;
    }

    public void logEvent(String eventType, String transactionId, Object detail) {
        AuditLog log = new AuditLog();
        log.setTransactionId(transactionId);
        log.setEventType(eventType);
        log.setTimestamp(LocalDateTime.now());

        try {
            String json = objectMapper.writeValueAsString(detail);
            log.setDetailJson(json);
        } catch (Exception e) {
            log.setDetailJson("{\"error\":\"Failed to serialize detail\"}");
        }

        auditRepo.save(log);
    }
}


