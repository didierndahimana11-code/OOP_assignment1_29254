package com.auca.taxrefund;

import com.auca.abstracts.RegisteredTaxPayer;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxassessment.TaxAssessment;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxRefund implements Identifiable, Validatable {

    private String refundId;
    private RegisteredTaxPayer taxPayer;
    private TaxAssessment assessment;
    private BigDecimal requestedAmount;
    private LocalDate requestDate;
    private String status;


    public TaxRefund(String refundId, RegisteredTaxPayer taxPayer, TaxAssessment assessment, 
                    BigDecimal requestedAmount, LocalDate requestDate, String status) {
        this.refundId = refundId;
        this.taxPayer = taxPayer;
        this.assessment = assessment;
        this.requestedAmount = requestedAmount;
        this.requestDate = requestDate;
        this.status = status;
    }


    public String getRefundId() {
        return refundId;
    }

    public void setRefundId(String refundId) {
        this.refundId = refundId;
    }

    public RegisteredTaxPayer getTaxPayer() {
        return taxPayer;
    }

    public void setTaxPayer(RegisteredTaxPayer taxPayer) {
        this.taxPayer = taxPayer;
    }

    public TaxAssessment getAssessment() {
        return assessment;
    }

    public void setAssessment(TaxAssessment assessment) {
        this.assessment = assessment;
    }

    public BigDecimal getRequestedAmount() {
        return requestedAmount;
    }

    public void setRequestedAmount(BigDecimal requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String getId() {
        return refundId;
    }

    @Override
    public String getDisplayName() {
        return "Refund " + refundId;
    }

    @Override
    public boolean isActive() {
        return "PENDING".equals(status) || "APPROVED".equals(status);
    }

    @Override
    public void validate() {
        if (refundId == null || refundId.isEmpty()) {
            throw new IllegalArgumentException("Refund ID cannot be empty");
        }
        if (taxPayer == null) {
            throw new IllegalArgumentException("Taxpayer cannot be null");
        }
        if (requestedAmount == null || requestedAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Requested amount must be positive");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("\n=== TAX REFUND ===");
        System.out.println("Refund ID: " + refundId);
        System.out.println("Taxpayer: " + taxPayer.getDisplayName() + " (TIN: " + taxPayer.getTin() + ")");
        if (assessment != null) {
            System.out.println("Assessment: " + assessment.getAssessmentId());
        }
        System.out.println("Requested Amount: " + requestedAmount);
        System.out.println("Request Date: " + requestDate);
        System.out.println("Status: " + status);
    }

    @Override
    public void getSummary() {
        System.out.println(refundId + " - " + taxPayer.getDisplayName() + " - " + requestedAmount + " (" + status + ")");
    }
}
