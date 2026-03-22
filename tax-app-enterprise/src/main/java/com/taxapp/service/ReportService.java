package com.taxapp.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.taxapp.entity.ComplianceStatus;
import com.taxapp.entity.ExceptionRecord;
import com.taxapp.entity.Severity;
import com.taxapp.entity.TaxResult;
import com.taxapp.entity.Transaction;
import com.taxapp.repository.ExceptionRepository;
import com.taxapp.repository.TaxResultRepository;
import com.taxapp.repository.TransactionRepository;

import DTO.CustomerReport;
import DTO.ExceptionSummaryReport;

@Service
public class ReportService {
    private final TransactionRepository txnRepo;
    private final TaxResultRepository taxRepo;
    private final ExceptionRepository exRepo;

    public ReportService(TransactionRepository txnRepo,
                         TaxResultRepository taxRepo,
                         ExceptionRepository exRepo) {
        this.txnRepo = txnRepo;
        this.taxRepo = taxRepo;
        this.exRepo = exRepo;
    }

    public CustomerReport generateCustomerReport(String customerId) {
        List<Transaction> txns = txnRepo.findByCustomerId(customerId);
        List<TaxResult> results = taxRepo.findByCustomerId(customerId);

        BigDecimal totalAmount = (BigDecimal) txns.stream().map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalReportedTax = txns.stream().map(Transaction::getReportedTax)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalExpectedTax = results.stream().map(TaxResult::getExpectedTax)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalTaxGap = results.stream().map(TaxResult::getTaxGap)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long nonCompliant = results.stream()
                .filter(r -> r.getComplianceStatus() != ComplianceStatus.COMPLIANT)
                .count();
        double complianceScore = results.isEmpty() ? 100.0 :
                100.0 - ((double) nonCompliant / results.size() * 100);

        return new CustomerReport(customerId, totalAmount, totalReportedTax,
                totalExpectedTax, totalTaxGap, complianceScore);
    }

    public ExceptionSummaryReport generateExceptionSummary() {
        List<ExceptionRecord> exceptions = exRepo.findAll();
        long total = exceptions.size();
        long high = exceptions.stream().filter(e -> e.getSeverity() == Severity.HIGH).count();
        long medium = exceptions.stream().filter(e -> e.getSeverity() == Severity.MEDIUM).count();
        long low = exceptions.stream().filter(e -> e.getSeverity() == Severity.LOW).count();

        Map<String, Long> customerCounts = exceptions.stream()
                .collect(Collectors.groupingBy(ExceptionRecord::getCustomerId, Collectors.counting()));

        return new ExceptionSummaryReport(total, high, medium, low, customerCounts);
    }
}

