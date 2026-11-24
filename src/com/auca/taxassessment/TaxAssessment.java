package com.auca.taxassessment;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxdeclaration.TaxDeclaration;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxAssessment implements Identifiable, Validatable {

    private String assessmentId;
    private TaxDeclaration declaration;
    private BigDecimal assessedTax;
    private BigDecimal adjustedAmount;
    private LocalDate assessmentDate;
    private String status;


    public TaxAssessment(String assessmentId, TaxDeclaration declaration, BigDecimal assessedTax, 
                        BigDecimal adjustedAmount, LocalDate assessmentDate, String status) {
        this.assessmentId = assessmentId;
        this.declaration = declaration;
        this.assessedTax = assessedTax;
        this.adjustedAmount = adjustedAmount;
        this.assessmentDate = assessmentDate;
        this.status = status;
    }


    public String getAssessmentId() {
        return assessmentId;
    }

    public void setAssessmentId(String assessmentId) {
        this.assessmentId = assessmentId;
    }

    public TaxDeclaration getDeclaration() {
        return declaration;
    }

    public void setDeclaration(TaxDeclaration declaration) {
        this.declaration = declaration;
    }

    public BigDecimal getAssessedTax() {
        return assessedTax;
    }

    public void setAssessedTax(BigDecimal assessedTax) {
        this.assessedTax = assessedTax;
    }

    public BigDecimal getAdjustedAmount() {
        return adjustedAmount;
    }

    public void setAdjustedAmount(BigDecimal adjustedAmount) {
        this.adjustedAmount = adjustedAmount;
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(LocalDate assessmentDate) {
        this.assessmentDate = assessmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String getId() {
        return assessmentId;
    }

    @Override
    public String getDisplayName() {
        return "Assessment " + assessmentId;
    }

    @Override
    public boolean isActive() {
        return "CONFIRMED".equals(status) || "PENDING_PAYMENT".equals(status);
    }

    @Override
    public void validate() {
        if (assessmentId == null || assessmentId.isEmpty()) {
            throw new IllegalArgumentException("Assessment ID cannot be empty");
        }
        if (declaration == null) {
            throw new IllegalArgumentException("Declaration cannot be null");
        }
        if (assessedTax == null || assessedTax.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Assessed tax must be non-negative");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("\n=== TAX ASSESSMENT ===");
        System.out.println("Assessment ID: " + assessmentId);
        System.out.println("Declaration: " + declaration.getDeclarationId());
        System.out.println("Taxpayer: " + declaration.getObligation().getTaxPayer().getDisplayName());
        System.out.println("Assessed Tax: " + assessedTax);
        System.out.println("Adjusted Amount: " + (adjustedAmount != null ? adjustedAmount : "0"));
        System.out.println("Assessment Date: " + assessmentDate);
        System.out.println("Status: " + status);
    }

    @Override
    public void getSummary() {
        System.out.println(assessmentId + " - " + assessedTax + " (" + status + ")");
    }
}
