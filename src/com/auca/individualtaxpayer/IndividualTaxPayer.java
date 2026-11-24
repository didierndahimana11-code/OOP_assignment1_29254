package com.auca.individualtaxpayer;

import com.auca.abstracts.RegisteredTaxPayer;

import java.math.BigDecimal;
import java.time.LocalDate;

public class IndividualTaxPayer extends RegisteredTaxPayer {

    private String nationalId;
    private String occupation;
    private String businessName;
    private LocalDate businessStartDate;
    private BigDecimal annualTurnover;
    private boolean resident;


    public IndividualTaxPayer(String partyId, String firstName, String lastName, String email, String phoneNumber, 
                             LocalDate dateOfBirth, String tin, LocalDate registrationDate, String taxpayerStatus, 
                             String district, String sector, String taxOffice, String nationalId, String occupation, 
                             String businessName, LocalDate businessStartDate, BigDecimal annualTurnover, boolean resident) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth, tin, registrationDate, taxpayerStatus, 
              district, sector, taxOffice);
        this.nationalId = nationalId;
        this.occupation = occupation;
        this.businessName = businessName;
        this.businessStartDate = businessStartDate;
        this.annualTurnover = annualTurnover;
        this.resident = resident;
    }


    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public LocalDate getBusinessStartDate() {
        return businessStartDate;
    }

    public void setBusinessStartDate(LocalDate businessStartDate) {
        this.businessStartDate = businessStartDate;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    public void setAnnualTurnover(BigDecimal annualTurnover) {
        this.annualTurnover = annualTurnover;
    }

    public boolean isResident() {
        return resident;
    }

    public void setResident(boolean resident) {
        this.resident = resident;
    }

    @Override
    public void printDetails() {
        System.out.println("\n=== INDIVIDUAL TAXPAYER ===");
        super.printDetails();
        System.out.println("National ID: " + nationalId);
        System.out.println("Occupation: " + occupation);
        System.out.println("Business Name: " + (businessName != null ? businessName : "N/A"));
        System.out.println("Business Start Date: " + (businessStartDate != null ? businessStartDate : "N/A"));
        System.out.println("Annual Turnover: " + (annualTurnover != null ? annualTurnover : "N/A"));
        System.out.println("Resident: " + (resident ? "Yes" : "No"));
    }

    @Override
    public void validate() {
        super.validate();
        if (nationalId == null || nationalId.isEmpty()) {
            throw new IllegalArgumentException("National ID cannot be empty");
        }
    }
}
