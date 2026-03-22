package com.taxapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.taxapp.entity.ExceptionRecord;
import com.taxapp.entity.Severity;
import com.taxapp.service.ExceptionService;

@RestController
@RequestMapping("/exceptions")
public class ExceptionRecordController {

    private final ExceptionService service;

    public ExceptionRecordController(ExceptionService service) {
        this.service = service;
    }

    @GetMapping
    public List<ExceptionRecord> getExceptions(
            @RequestParam(required = false) String customerId,
            @RequestParam(required = false) Severity severity,
            @RequestParam(required = false) String ruleName) {
        return service.getExceptions(customerId, severity, ruleName);
    }
}
