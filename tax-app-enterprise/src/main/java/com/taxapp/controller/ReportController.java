package com.taxapp.controller;

import org.springframework.web.bind.annotation.*;

import com.taxapp.service.ReportService;

import DTO.CustomerReport;
import DTO.ExceptionSummaryReport;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    
    @GetMapping("/customer/{customerId}")
    public CustomerReport getCustomerReport(@PathVariable String customerId) {
        return reportService.generateCustomerReport(customerId);
    }

    
    @GetMapping("/exceptions")
    public ExceptionSummaryReport getExceptionSummary() {
        return reportService.generateExceptionSummary();
    }
}