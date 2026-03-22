package com.taxapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taxapp.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {}
