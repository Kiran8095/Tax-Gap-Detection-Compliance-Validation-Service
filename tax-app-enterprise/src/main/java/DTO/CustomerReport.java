package DTO;

import java.math.BigDecimal;

public class CustomerReport {
    private String customerId;
    private BigDecimal totalAmount;
    private BigDecimal totalReportedTax;
    private BigDecimal totalExpectedTax;
    private BigDecimal totalTaxGap;
    private double complianceScore;

    public CustomerReport(String customerId,
                          BigDecimal totalAmount,
                          BigDecimal totalReportedTax,
                          BigDecimal totalExpectedTax,
                          BigDecimal totalTaxGap,
                          double complianceScore) {
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.totalReportedTax = totalReportedTax;
        this.totalExpectedTax = totalExpectedTax;
        this.totalTaxGap = totalTaxGap;
        this.complianceScore = complianceScore;
    }

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public BigDecimal getTotalReportedTax() {
		return totalReportedTax;
	}

	public void setTotalReportedTax(BigDecimal totalReportedTax) {
		this.totalReportedTax = totalReportedTax;
	}

	public BigDecimal getTotalExpectedTax() {
		return totalExpectedTax;
	}

	public void setTotalExpectedTax(BigDecimal totalExpectedTax) {
		this.totalExpectedTax = totalExpectedTax;
	}

	public BigDecimal getTotalTaxGap() {
		return totalTaxGap;
	}

	public void setTotalTaxGap(BigDecimal totalTaxGap) {
		this.totalTaxGap = totalTaxGap;
	}

	public double getComplianceScore() {
		return complianceScore;
	}

	public void setComplianceScore(double complianceScore) {
		this.complianceScore = complianceScore;
	}

    
}

