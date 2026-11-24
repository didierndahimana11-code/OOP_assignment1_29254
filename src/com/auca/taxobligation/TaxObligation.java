package com.auca.taxobligation;

import com.auca.abstracts.RegisteredTaxPayer;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxtype.TaxType;

import java.time.LocalDate;

public class TaxObligation implements Identifiable, Validatable {

    private String obligationId;
    private RegisteredTaxPayer taxPayer;
    private TaxType taxType;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private LocalDate dueDate;


    public TaxObligation(String obligationId, RegisteredTaxPayer taxPayer, TaxType taxType, 
                        LocalDate periodStart, LocalDate periodEnd, LocalDate dueDate) {
        this.obligationId = obligationId;
        this.taxPayer = taxPayer;
        this.taxType = taxType;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.dueDate = dueDate;
    }


    public String getObligationId() {
        return obligationId;
    }

    public void setObligationId(String obligationId) {
        this.obligationId = obligationId;
    }

    public RegisteredTaxPayer getTaxPayer() {
        return taxPayer;
    }

    public void setTaxPayer(RegisteredTaxPayer taxPayer) {
        this.taxPayer = taxPayer;
    }

    public TaxType getTaxType() {
        return taxType;
    }

    public void setTaxType(TaxType taxType) {
        this.taxType = taxType;
    }

    public LocalDate getPeriodStart() {
        return periodStart;
    }

    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDate getPeriodEnd() {
        return periodEnd;
    }

    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String getId() {
        return obligationId;
    }

    @Override
    public String getDisplayName() {
        return "Obligation " + obligationId + " - " + taxType.getTaxName();
    }

    @Override
    public boolean isActive() {
        return dueDate.isAfter(LocalDate.now());
    }

    @Override
    public void validate() {
        if (obligationId == null || obligationId.isEmpty()) {
            throw new IllegalArgumentException("Obligation ID cannot be empty");
        }
        if (taxPayer == null) {
            throw new IllegalArgumentException("Tax Payer cannot be null");
        }
        if (taxType == null) {
            throw new IllegalArgumentException("Tax Type cannot be null");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("\n=== TAX OBLIGATION ===");
        System.out.println("Obligation ID: " + obligationId);
        System.out.println("Taxpayer: " + taxPayer.getDisplayName() + " (TIN: " + taxPayer.getTin() + ")");
        System.out.println("Tax Type: " + taxType.getTaxName());
        System.out.println("Period: " + periodStart + " to " + periodEnd);
        System.out.println("Due Date: " + dueDate);
        System.out.println("Status: " + (isActive() ? "Active" : "Expired"));
    }

    @Override
    public void getSummary() {
        System.out.println(obligationId + " - " + taxPayer.getDisplayName() + " - " + taxType.getTaxName() + " (Due: " + dueDate + ")");
    }
}
