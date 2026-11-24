package com.auca.corporatetaxpayer;

import com.auca.abstracts.RegisteredTaxPayer;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CorporateTaxPayer extends RegisteredTaxPayer {

    private String companyRegistrationNo;
    private String legalName;
    private LocalDate incorporationDate;
    private String businessSector;
    private String authorizedRepresentative;
    private BigDecimal annualTurnover;


    public CorporateTaxPayer(String partyId, String firstName, String lastName, String email, String phoneNumber, 
                            LocalDate dateOfBirth, String tin, LocalDate registrationDate, String taxpayerStatus, 
                            String district, String sector, String taxOffice, String companyRegistrationNo, 
                            String legalName, LocalDate incorporationDate, String businessSector, 
                            String authorizedRepresentative, BigDecimal annualTurnover) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth, tin, registrationDate, taxpayerStatus, 
              district, sector, taxOffice);
        this.companyRegistrationNo = companyRegistrationNo;
        this.legalName = legalName;
        this.incorporationDate = incorporationDate;
        this.businessSector = businessSector;
        this.authorizedRepresentative = authorizedRepresentative;
        this.annualTurnover = annualTurnover;
    }


    public String getCompanyRegistrationNo() {
        return companyRegistrationNo;
    }

    public void setCompanyRegistrationNo(String companyRegistrationNo) {
        this.companyRegistrationNo = companyRegistrationNo;
    }

    public String getLegalName() {
        return legalName;
    }

    public void setLegalName(String legalName) {
        this.legalName = legalName;
    }

    public LocalDate getIncorporationDate() {
        return incorporationDate;
    }

    public void setIncorporationDate(LocalDate incorporationDate) {
        this.incorporationDate = incorporationDate;
    }

    public String getBusinessSector() {
        return businessSector;
    }

    public void setBusinessSector(String businessSector) {
        this.businessSector = businessSector;
    }

    public String getAuthorizedRepresentative() {
        return authorizedRepresentative;
    }

    public void setAuthorizedRepresentative(String authorizedRepresentative) {
        this.authorizedRepresentative = authorizedRepresentative;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    public void setAnnualTurnover(BigDecimal annualTurnover) {
        this.annualTurnover = annualTurnover;
    }

    @Override
    public void printDetails() {
        System.out.println("\n=== CORPORATE TAXPAYER ===");
        super.printDetails();
        System.out.println("Company Registration No: " + companyRegistrationNo);
        System.out.println("Legal Name: " + legalName);
        System.out.println("Incorporation Date: " + incorporationDate);
        System.out.println("Business Sector: " + businessSector);
        System.out.println("Authorized Representative: " + authorizedRepresentative);
        System.out.println("Annual Turnover: " + annualTurnover);
    }

    @Override
    public void validate() {
        super.validate();
        if (companyRegistrationNo == null || companyRegistrationNo.isEmpty()) {
            throw new IllegalArgumentException("Company Registration Number cannot be empty");
        }
        if (legalName == null || legalName.isEmpty()) {
            throw new IllegalArgumentException("Legal Name cannot be empty");
        }
    }
}
