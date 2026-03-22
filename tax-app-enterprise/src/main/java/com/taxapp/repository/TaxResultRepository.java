package com.taxapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taxapp.entity.TaxResult;

public interface TaxResultRepository extends JpaRepository<TaxResult, Long> {
    List<TaxResult> findByTransactionId(String transactionId);
    List<TaxResult> findByCustomerId(String customerId);
}
