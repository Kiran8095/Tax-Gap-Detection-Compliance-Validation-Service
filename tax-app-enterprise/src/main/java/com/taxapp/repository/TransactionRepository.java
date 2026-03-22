package com.taxapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taxapp.entity.TaxResult;
import com.taxapp.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
    List<Transaction> findByCustomerId(String customerId);

	void save(TaxResult taxResult);
	
}
