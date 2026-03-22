package com.taxapp.service;

import com.taxapp.entity.*;
import com.taxapp.repository.TransactionRepository;
import DTO.TransactionResult;
import DTO.ValidationResult;

import org.json.JSONException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private TransactionRepository transactionRepo;

    @Mock
    private TaxGapService taxGapService;

    @Mock
    private RuleEngineService ruleEngine;

    @Mock
    private AuditService auditService;

    @Mock
    private ExceptionService exceptionService;

    @InjectMocks
    private TransactionService transactionService;

    private Transaction validTxn;

    @BeforeEach
    void setup() {
        validTxn = new Transaction();
        validTxn.setTransactionId("TXN1");
        validTxn.setCustomerId("CUST1");
        validTxn.setAmount(BigDecimal.valueOf(1000));
        validTxn.setTaxRate(BigDecimal.valueOf(10));
        validTxn.setReportedTax(BigDecimal.valueOf(100));
        validTxn.setDate(java.time.LocalDate.now());  
        validTxn.setTransactionType(TransactionType.SALE);
    }

    @Test
    void shouldProcessValidTransaction() throws JSONException {
        TaxResult taxResult = new TaxResult();

        when(taxGapService.computeTaxGap(validTxn)).thenReturn(taxResult);

        List<TransactionResult> results = transactionService.processTransactions(List.of(validTxn));

        assertEquals(1, results.size());
        verify(transactionRepo, atLeastOnce()).save(any(Transaction.class));
        verify(ruleEngine, times(1)).executeRules(validTxn);
        verify(auditService, times(1)).logEvent(anyString(), anyString(), any());
    }

    @Test
    void shouldFailValidation_whenAmountInvalid() throws JSONException {
        validTxn.setAmount(BigDecimal.ZERO);

        List<TransactionResult> results = transactionService.processTransactions(List.of(validTxn));

        assertEquals(1, results.size());
        assertEquals(ValidationStatus.FAILURE, validTxn.getValidationStatus());

        verify(ruleEngine, never()).executeRules(any());
        verify(exceptionService, atLeastOnce()).logException(any(), any(), any(), any(), any());
    }

    @Test
    void shouldFailValidation_whenFieldsMissing() throws JSONException {
        Transaction txn = new Transaction();
        txn.setTransactionId("TXN2");

        List<TransactionResult> results = transactionService.processTransactions(List.of(txn));

        assertEquals(1, results.size());
        verify(exceptionService, atLeastOnce()).logException(any(), any(), any(), any(), any());
    }

    @Test
    void shouldReturnAllTransactions() {
        when(transactionRepo.findAll()).thenReturn(List.of(validTxn));

        List<Transaction> list = transactionService.getAllTransactions();

        assertEquals(1, list.size());
    }

    @Test
    void shouldReturnTransactionsByCustomerId() {
        when(transactionRepo.findByCustomerId("CUST1")).thenReturn(List.of(validTxn));

        List<Transaction> list = transactionService.getByCustomerId("CUST1");

        assertEquals(1, list.size());
    }
}