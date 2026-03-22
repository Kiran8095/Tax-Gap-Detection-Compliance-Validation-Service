package com.taxapp.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.taxapp.entity.ComplianceStatus;
import com.taxapp.entity.TaxResult;
import com.taxapp.entity.Transaction;

@Service
public class TaxGapService {
    public TaxResult computeTaxGap(Transaction txn) {
    	
        BigDecimal expectedTax = txn.getAmount().multiply(txn.getTaxRate());
        BigDecimal reportedTax = txn.getReportedTax();
        BigDecimal taxGap = reportedTax != null ? expectedTax.subtract(reportedTax) : null;

        ComplianceStatus status;
        if (reportedTax == null) status = ComplianceStatus.NON_COMPLIANT;
        else if (taxGap.abs().compareTo(BigDecimal.ONE) <= 0) status = ComplianceStatus.COMPLIANT;
        else if (taxGap.compareTo(BigDecimal.ONE) > 0) status = ComplianceStatus.UNDERPAID;
        else status = ComplianceStatus.OVERPAID;

        TaxResult result = new TaxResult();
        result.setTransactionId(txn.getTransactionId());
        result.setCustomerId(txn.getCustomerId());
        result.setExpectedTax(expectedTax);
        result.setTaxGap(taxGap);
        result.setComplianceStatus(status);
        return result;
    }
}

