package com.taxapp.service;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.taxapp.entity.Severity;
import com.taxapp.repository.ExceptionRepository;

@ExtendWith(MockitoExtension.class)
class ExceptionServiceTest {

    @Mock
    private ExceptionRepository exceptionRepo;

    @InjectMocks
    private ExceptionService exceptionService;

    @Test
    void shouldLogException() {
        exceptionService.logException("TXN1", "CUST1", "RULE", Severity.HIGH, "Error");

        verify(exceptionRepo, times(1)).save(any());
    }
}