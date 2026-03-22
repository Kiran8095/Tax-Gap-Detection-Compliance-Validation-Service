package com.taxapp.service;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;



import static org.mockito.ArgumentMatchers.any;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import com.taxapp.repository.AuditLogRepository;


@ExtendWith(MockitoExtension.class)
class AuditServiceTest {

    @Mock
    private AuditLogRepository auditRepo;

    @InjectMocks
    private AuditService auditService;

    @Test
    void shouldSaveAuditLog() {
        auditService.logEvent("TXN1", "SUCCESS","TestData");

        verify(auditRepo, times(1)).save(any());
    }
}
