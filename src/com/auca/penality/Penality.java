package com.auca.penality;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxobligation.TaxObligation;

import java.math.BigDecimal;

public class Penality implements Identifiable, Validatable {

    private String penalityId;
    private TaxObligation obligation;
    private String penalityType;
    private BigDecimal baseAmount;
    private BigDecimal penalityRate;
    private BigDecimal penalityAmount;


    public Penality(String penalityId, TaxObligation obligation, String penalityType, 
                   BigDecimal baseAmount, BigDecimal penalityRate, BigDecimal penalityAmount) {
        this.penalityId = penalityId;
        this.obligation = obligation;
        this.penalityType = penalityType;
        this.baseAmount = baseAmount;
        this.penalityRate = penalityRate;
        this.penalityAmount = penalityAmount;
    }


    public String getPenalityId() {
        return penalityId;
    }

    public void setPenalityId(String penalityId) {
        this.penalityId = penalityId;
    }

    public TaxObligation getObligation() {
        return obligation;
    }

    public void setObligation(TaxObligation obligation) {
        this.obligation = obligation;
    }

    public String getPenalityType() {
        return penalityType;
    }

    public void setPenalityType(String penalityType) {
        this.penalityType = penalityType;
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(BigDecimal baseAmount) {
        this.baseAmount = baseAmount;
    }

    public BigDecimal getPenalityRate() {
        return penalityRate;
    }

    public void setPenalityRate(BigDecimal penalityRate) {
        this.penalityRate = penalityRate;
    }

    public BigDecimal getPenalityAmount() {
        return penalityAmount;
    }

    public void setPenalityAmount(BigDecimal penalityAmount) {
        this.penalityAmount = penalityAmount;
    }


    public void calculatePenality() {
        if (baseAmount != null && penalityRate != null) {
            this.penalityAmount = baseAmount.multiply(penalityRate).divide(new BigDecimal("100"));
        }
    }

    @Override
    public String getId() {
        return penalityId;
    }

    @Override
    public String getDisplayName() {
        return "Penalty " + penalityId + " - " + penalityType;
    }

    @Override
    public boolean isActive() {
        return penalityAmount != null && penalityAmount.compareTo(BigDecimal.ZERO) > 0;
    }

    @Override
    public void validate() {
        if (penalityId == null || penalityId.isEmpty()) {
            throw new IllegalArgumentException("Penalty ID cannot be empty");
        }
        if (obligation == null) {
            throw new IllegalArgumentException("Obligation cannot be null");
        }
        if (penalityAmount == null || penalityAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Penalty amount must be non-negative");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("\n=== PENALTY ===");
        System.out.println("Penalty ID: " + penalityId);
        System.out.println("Obligation: " + obligation.getObligationId());
        System.out.println("Taxpayer: " + obligation.getTaxPayer().getDisplayName());
        System.out.println("Penalty Type: " + penalityType);
        System.out.println("Base Amount: " + baseAmount);
        System.out.println("Penalty Rate: " + penalityRate + "%");
        System.out.println("Penalty Amount: " + penalityAmount);
    }

    @Override
    public void getSummary() {
        System.out.println(penalityId + " - " + penalityType + " - " + penalityAmount);
    }
}
