package com.auca.taxclearance;

import com.auca.abstracts.RegisteredTaxPayer;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.revenueofficer.RevenueOfficer;

import java.time.LocalDate;

public class TaxClearance implements Identifiable, Validatable {

    private String clearanceId;
    private RegisteredTaxPayer taxPayer;
    private LocalDate requestDate;
    private LocalDate expiryDate;
    private String status;
    private RevenueOfficer approvedBy;


    public TaxClearance(String clearanceId, RegisteredTaxPayer taxPayer, LocalDate requestDate, 
                       LocalDate expiryDate, String status, RevenueOfficer approvedBy) {
        this.clearanceId = clearanceId;
        this.taxPayer = taxPayer;
        this.requestDate = requestDate;
        this.expiryDate = expiryDate;
        this.status = status;
        this.approvedBy = approvedBy;
    }


    public String getClearanceId() {
        return clearanceId;
    }

    public void setClearanceId(String clearanceId) {
        this.clearanceId = clearanceId;
    }

    public RegisteredTaxPayer getTaxPayer() {
        return taxPayer;
    }

    public void setTaxPayer(RegisteredTaxPayer taxPayer) {
        this.taxPayer = taxPayer;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public RevenueOfficer getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(RevenueOfficer approvedBy) {
        this.approvedBy = approvedBy;
    }

    @Override
    public String getId() {
        return clearanceId;
    }

    @Override
    public String getDisplayName() {
        return "Clearance " + clearanceId;
    }

    @Override
    public boolean isActive() {
        return "ISSUED".equals(status) && expiryDate != null && expiryDate.isAfter(LocalDate.now());
    }

    @Override
    public void validate() {
        if (clearanceId == null || clearanceId.isEmpty()) {
            throw new IllegalArgumentException("Clearance ID cannot be empty");
        }
        if (taxPayer == null) {
            throw new IllegalArgumentException("Taxpayer cannot be null");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("\n=== TAX CLEARANCE ===");
        System.out.println("Clearance ID: " + clearanceId);
        System.out.println("Taxpayer: " + taxPayer.getDisplayName() + " (TIN: " + taxPayer.getTin() + ")");
        System.out.println("Request Date: " + requestDate);
        System.out.println("Expiry Date: " + (expiryDate != null ? expiryDate : "N/A"));
        System.out.println("Status: " + status);
        if (approvedBy != null) {
            System.out.println("Approved By: " + approvedBy.getDisplayName());
        }
    }

    @Override
    public void getSummary() {
        System.out.println(clearanceId + " - " + taxPayer.getDisplayName() + " (" + status + ")");
    }
}
