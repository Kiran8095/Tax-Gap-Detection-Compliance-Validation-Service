
package com.taxapp.service;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.taxapp.entity.Rule;
import com.taxapp.entity.Severity;
import com.taxapp.entity.TaxResult;
import com.taxapp.entity.Transaction;
import com.taxapp.entity.ValidationStatus;

import com.taxapp.repository.TransactionRepository;


import DTO.TransactionResult;
import DTO.ValidationResult;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepo;
    private final TaxGapService taxGapService;
    private final RuleEngineService ruleEngine;
    private final AuditService auditService;
    private final  ExceptionService exceptionService;
   

    public TransactionService(TransactionRepository transactionRepo,
                              TaxGapService taxGapService,
                              RuleEngineService ruleEngine,
                              AuditService auditService,
                              ExceptionService exceptionService
                             ) {
        this.transactionRepo = transactionRepo;
        this.taxGapService = taxGapService;
        this.ruleEngine = ruleEngine;
        this.auditService = auditService;
        this.exceptionService=exceptionService;
       
    }

    public List<TransactionResult> processTransactions(List<Transaction> txns) throws JSONException  {
        List<TransactionResult> results = new ArrayList<>();
        for (Transaction txn : txns) {
        	//ValidationResult validation = validate(txn);
        	List<ValidationResult> errors = validate(txn);
        	if (errors.isEmpty())
             {
                txn.setValidationStatus(ValidationStatus.SUCCESS);
                transactionRepo.save(txn);

                TaxResult taxResult = taxGapService.computeTaxGap(txn);
                transactionRepo.save(taxResult);
                ruleEngine.executeRules(txn);
                auditService.logEvent("TAX_COMPUTATION", txn.getTransactionId(), taxResult);

                results.add(new TransactionResult(txn, taxResult));
            } else {
                txn.setValidationStatus(ValidationStatus.FAILURE);
                transactionRepo.save(txn);
                auditService.logEvent("VALIDATION_FAILURE", txn.getTransactionId(), txn.getFailureReason());
                
                for (ValidationResult error : errors) {
                    exceptionService.logException(
                        txn.getTransactionId(),
                        txn.getCustomerId(),
                        error.getRuleName(),
                        error.getSeverity(),
                        error.getReason()
                    );
                }
                results.add(new TransactionResult(txn, null));
            }
        }
        return results;
    }

    private List<ValidationResult> validate(Transaction txn) {
    	List<ValidationResult> errors = new ArrayList<>();
    	   if (txn.getAmount() == null || txn.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
    		   errors.add(new ValidationResult(false,"AmountValidation", Severity.HIGH, "Invalid amount"));
    	    }
    	   if (txn.getDate() == null) {
    	        errors.add(new ValidationResult(false,"DateValidation", Severity.MEDIUM, "Invalid date"));
    	    }
    	    if (txn.getReportedTax() == null) {
    	        errors.add(new ValidationResult(false,"ReportedTaxValidation", Severity.MEDIUM, "Reported tax missing"));
    	    }
    	    if (txn.getTaxRate() == null || txn.getTaxRate().compareTo(BigDecimal.ZERO) <= 0) {
    	        errors.add(new ValidationResult(false,"TaxRateValidation", Severity.HIGH, "Invalid tax rate"));
    	    }
    	    if (txn.getTransactionType() == null) {
    	        errors.add(new ValidationResult(false,"TransactionTypeValidation", Severity.LOW, "Invalid transaction type"));
    	    }
    	    return errors;
    }
    
    
    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }

	public List<Transaction> getByCustomerId(String id) {
		
		return transactionRepo.findByCustomerId(id);
	}
}

