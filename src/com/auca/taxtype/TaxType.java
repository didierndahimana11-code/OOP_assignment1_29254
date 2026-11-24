package com.auca.taxtype;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;

import java.math.BigDecimal;

public class TaxType implements Identifiable, Validatable {

    private String taxTypeId;
    private String taxCode;
    private String taxName;
    private BigDecimal rate;
    private String filingFrequency;
    private boolean active;


    public TaxType(String taxTypeId, String taxCode, String taxName, BigDecimal rate, String filingFrequency, boolean active) {
        this.taxTypeId = taxTypeId;
        this.taxCode = taxCode;
        this.taxName = taxName;
        this.rate = rate;
        this.filingFrequency = filingFrequency;
        this.active = active;
    }


    public String getTaxTypeId() {
        return taxTypeId;
    }

    public void setTaxTypeId(String taxTypeId) {
        this.taxTypeId = taxTypeId;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public String getTaxName() {
        return taxName;
    }

    public void setTaxName(String taxName) {
        this.taxName = taxName;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public String getFilingFrequency() {
        return filingFrequency;
    }

    public void setFilingFrequency(String filingFrequency) {
        this.filingFrequency = filingFrequency;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getId() {
        return taxTypeId;
    }

    @Override
    public String getDisplayName() {
        return taxName + " (" + taxCode + ")";
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public void validate() {
        if (taxTypeId == null || taxTypeId.isEmpty()) {
            throw new IllegalArgumentException("Tax Type ID cannot be empty");
        }
        if (taxCode == null || taxCode.isEmpty()) {
            throw new IllegalArgumentException("Tax Code cannot be empty");
        }
        if (rate == null || rate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Tax Rate must be non-negative");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("\n=== TAX TYPE ===");
        System.out.println("Tax Type ID: " + taxTypeId);
        System.out.println("Tax Code: " + taxCode);
        System.out.println("Tax Name: " + taxName);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Filing Frequency: " + filingFrequency);
        System.out.println("Active: " + (active ? "Yes" : "No"));
    }

    @Override
    public void getSummary() {
        System.out.println(taxTypeId + " - " + taxName + " (" + rate + "%)");
    }
}
