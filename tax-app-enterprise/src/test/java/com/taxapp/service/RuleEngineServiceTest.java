package com.taxapp.service;

import com.taxapp.entity.*;
import com.taxapp.repository.RuleRepository;
import org.json.JSONException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
class RuleEngineServiceTest {

    @Mock
    private RuleRepository ruleRepo;

    @Mock
    private ExceptionService exceptionService;

    @InjectMocks
    private RuleEngineService ruleEngineService;

    private Transaction txn;

    @BeforeEach
    void setup() {
        txn = new Transaction();
        txn.setTransactionId("TXN1");
        txn.setCustomerId("CUST1");
        txn.setAmount(BigDecimal.valueOf(2000)); // default
        txn.setTaxRate(BigDecimal.valueOf(5));
        txn.setTransactionType(TransactionType.SALE);
        txn.setDate(LocalDate.now());

        assertNotNull(ruleEngineService);
        assertNotNull(exceptionService);
    }

    @Test
    void shouldTriggerHighValueTransactionRule() throws JSONException {
        Rule rule = new Rule();
        rule.setRuleName("HighValueTransaction");
        rule.setConfigJson("{\"threshold\":1000}");
        rule.setEnabled(true);

        when(ruleRepo.findByEnabledTrue()).thenReturn(List.of(rule));

        ruleEngineService.executeRules(txn);

        verify(exceptionService, times(1)).logException(
                eq("TXN1"), eq("CUST1"), eq("HighValueTransaction"), eq(Severity.HIGH), contains("exceeds threshold")
        );
    }

    @Test
    void shouldTriggerRefundValidationRule() throws JSONException {
        txn.setTransactionType(TransactionType.REFUND);
        txn.setAmount(BigDecimal.valueOf(2000)); // refund amount > threshold

        Rule rule = new Rule();
        rule.setRuleName("RefundValidation");
        rule.setConfigJson("{\"threshold\":1000}");
        rule.setEnabled(true);

        when(ruleRepo.findByEnabledTrue()).thenReturn(List.of(rule));

        ruleEngineService.executeRules(txn);

        verify(exceptionService, times(1)).logException(
                eq("TXN1"), eq("CUST1"), eq("RefundValidation"), eq(Severity.HIGH), contains("exceeds allowed threshold")
        );
    }

    @Test
    void shouldTriggerGSTSlabViolationRule() throws JSONException {
        Rule rule = new Rule();
        rule.setRuleName("GSTSlabViolation");
        rule.setConfigJson("""
            { "slabs": [ { "threshold": 1000, "requiredRate": 12 } ] }
        """);
        rule.setEnabled(true);

        txn.setAmount(BigDecimal.valueOf(2000));
        txn.setTaxRate(BigDecimal.valueOf(5));

        when(ruleRepo.findByEnabledTrue()).thenReturn(List.of(rule));

        ruleEngineService.executeRules(txn);

        verify(exceptionService, times(1)).logException(
                eq("TXN1"), eq("CUST1"), eq("GSTSlabViolation"), eq(Severity.MEDIUM), contains("lower than required")
        );
    }

    @Test
    void shouldDoNothingWhenNoRules() throws JSONException {
        when(ruleRepo.findByEnabledTrue()).thenReturn(List.of());

        ruleEngineService.executeRules(txn);

        verify(exceptionService, never()).logException(any(), any(), any(), any(), any());
    }
}