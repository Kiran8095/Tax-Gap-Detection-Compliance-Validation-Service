
package com.taxapp.controller;
import java.util.List;

import jakarta.validation.Valid;

import org.json.JSONException;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.taxapp.entity.Transaction;
import com.taxapp.service.TransactionService;

import DTO.TransactionResult;

@RestController
@RequestMapping("/transactions")
@Validated 
public class TransactionController {
	 private final TransactionService service;

	    // Constructor injection (Spring will auto-wire this)
	    public TransactionController(TransactionService service) {
	        this.service = service;
	    }

	    
	    @PostMapping("/upload")
	    public ResponseEntity<List<TransactionResult>> upload(
	            @RequestBody List<@Valid Transaction> txns) throws JSONException {

	        return ResponseEntity.ok(service.processTransactions(txns));
	    }
	    
	    
	    
	    @GetMapping("/ping")
	    public String ping() { return "pong"; }
      
	    @GetMapping
	    public ResponseEntity<List<Transaction>> getAllTransactions() {
	        return ResponseEntity.ok(service.getAllTransactions());
	    }
	    
	    @GetMapping("/customer/{id}")
	    public ResponseEntity<List<Transaction>> getByCustomer(@PathVariable String id) {
	        return ResponseEntity.ok(service.getByCustomerId(id));
	    }
	    
	   
}
