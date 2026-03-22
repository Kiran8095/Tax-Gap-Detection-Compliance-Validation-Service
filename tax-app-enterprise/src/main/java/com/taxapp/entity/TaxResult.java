package com.taxapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;



import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
@Data
@Table(name = "tax_results")
public class TaxResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionId;
    private String customerId; 
    public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	private BigDecimal expectedTax;
    private BigDecimal taxGap;

    @Enumerated(EnumType.STRING)
    private ComplianceStatus complianceStatus;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public BigDecimal getExpectedTax() {
		return expectedTax;
	}

	public void setExpectedTax(BigDecimal expectedTax) {
		this.expectedTax = expectedTax;
	}

	public BigDecimal getTaxGap() {
		return taxGap;
	}

	public void setTaxGap(BigDecimal taxGap) {
		this.taxGap = taxGap;
	}

	public ComplianceStatus getComplianceStatus() {
		return complianceStatus;
	}

	public void setComplianceStatus(ComplianceStatus complianceStatus) {
		this.complianceStatus = complianceStatus;
	}

	
}
