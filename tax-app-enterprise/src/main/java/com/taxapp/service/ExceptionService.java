package com.taxapp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.taxapp.entity.ExceptionRecord;
import com.taxapp.entity.Severity;
import com.taxapp.entity.Transaction;
import com.taxapp.repository.ExceptionRepository;

@Service
public class ExceptionService {
    private final ExceptionRepository repo;

    public ExceptionService(ExceptionRepository repo) {
        this.repo = repo;
    }

    public ExceptionRecord logException(String txnId, String custId, String ruleName,
            Severity severity, String message) {
ExceptionRecord record = new ExceptionRecord();
record.setTransactionId(txnId);
record.setCustomerId(custId);
record.setRuleName(ruleName);
record.setSeverity(severity);
record.setMessage(message);
record.setTimestamp(LocalDateTime.now());
return repo.save(record);
}

    

        public List<ExceptionRecord> getExceptions(String customerId, Severity severity, String ruleName) {
            if (customerId != null && severity != null && ruleName != null) {
                return repo.findByCustomerIdAndSeverityAndRuleName(customerId, severity, ruleName);
            } else if (customerId != null && severity != null) {
                return repo.findByCustomerIdAndSeverity(customerId, severity);
            } else if (customerId != null && ruleName != null) {
                return repo.findByCustomerIdAndRuleName(customerId, ruleName);
            } else if (severity != null && ruleName != null) {
                return repo.findBySeverityAndRuleName(severity, ruleName);
            } else if (customerId != null) {
                return repo.findByCustomerId(customerId);
            } else if (severity != null) {
                return repo.findBySeverity(severity);
            } else if (ruleName != null) {
                return repo.findByRuleName(ruleName);
            } else {
                return repo.findAll();
            }
        }
    }

    


