package com.auca.taxdeclaration;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxobligation.TaxObligation;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxDeclaration implements Identifiable, Validatable {

    private String declarationId;
    private TaxObligation obligation;
    private LocalDate filingDate;
    private BigDecimal taxableAmount;
    private BigDecimal declaredTax;
    private String status;


    public TaxDeclaration(String declarationId, TaxObligation obligation, LocalDate filingDate, 
                         BigDecimal taxableAmount, BigDecimal declaredTax, String status) {
        this.declarationId = declarationId;
        this.obligation = obligation;
        this.filingDate = filingDate;
        this.taxableAmount = taxableAmount;
        this.declaredTax = declaredTax;
        this.status = status;
    }


    public String getDeclarationId() {
        return declarationId;
    }

    public void setDeclarationId(String declarationId) {
        this.declarationId = declarationId;
    }

    public TaxObligation getObligation() {
        return obligation;
    }

    public void setObligation(TaxObligation obligation) {
        this.obligation = obligation;
    }

    public LocalDate getFilingDate() {
        return filingDate;
    }

    public void setFilingDate(LocalDate filingDate) {
        this.filingDate = filingDate;
    }

    public BigDecimal getTaxableAmount() {
        return taxableAmount;
    }

    public void setTaxableAmount(BigDecimal taxableAmount) {
        this.taxableAmount = taxableAmount;
    }

    public BigDecimal getDeclaredTax() {
        return declaredTax;
    }

    public void setDeclaredTax(BigDecimal declaredTax) {
        this.declaredTax = declaredTax;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String getId() {
        return declarationId;
    }

    @Override
    public String getDisplayName() {
        return "Declaration " + declarationId;
    }

    @Override
    public boolean isActive() {
        return "PENDING".equals(status) || "UNDER_REVIEW".equals(status);
    }

    @Override
    public void validate() {
        if (declarationId == null || declarationId.isEmpty()) {
            throw new IllegalArgumentException("Declaration ID cannot be empty");
        }
        if (obligation == null) {
            throw new IllegalArgumentException("Obligation cannot be null");
        }
        if (taxableAmount == null || taxableAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Taxable amount must be non-negative");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("\n=== TAX DECLARATION ===");
        System.out.println("Declaration ID: " + declarationId);
        System.out.println("Obligation: " + obligation.getObligationId());
        System.out.println("Taxpayer: " + obligation.getTaxPayer().getDisplayName());
        System.out.println("Filing Date: " + filingDate);
        System.out.println("Taxable Amount: " + taxableAmount);
        System.out.println("Declared Tax: " + declaredTax);
        System.out.println("Status: " + status);
    }

    @Override
    public void getSummary() {
        System.out.println(declarationId + " - " + obligation.getTaxPayer().getDisplayName() + 
                          " - " + declaredTax + " (" + status + ")");
    }
}
