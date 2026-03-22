package com.taxapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taxapp.entity.ExceptionRecord;
import com.taxapp.entity.Severity;

public interface ExceptionRepository extends JpaRepository<ExceptionRecord, Long> {
    List<ExceptionRecord> findByCustomerId(String customerId);
    List<ExceptionRecord> findBySeverity(Severity severity);
    List<ExceptionRecord> findByRuleName(String ruleName);
    
    
    List<ExceptionRecord> findByCustomerIdAndSeverity(String customerId, Severity severity);
    List<ExceptionRecord> findByCustomerIdAndRuleName(String customerId, String ruleName);
    List<ExceptionRecord> findBySeverityAndRuleName(Severity severity, String ruleName);
    List<ExceptionRecord> findByCustomerIdAndSeverityAndRuleName(String customerId, Severity severity, String ruleName);
}
