package com.auca.main;

import com.auca.abstracts.RegisteredTaxPayer;
import com.auca.abstracts.TaxParty;
import com.auca.corporatetaxpayer.CorporateTaxPayer;
import com.auca.individualtaxpayer.IndividualTaxPayer;
import com.auca.interfaces.Identifiable;
import com.auca.penality.Penality;
import com.auca.revenueofficer.RevenueOfficer;
import com.auca.taxassessment.TaxAssessment;
import com.auca.taxclearance.TaxClearance;
import com.auca.taxdeclaration.TaxDeclaration;
import com.auca.taxobligation.TaxObligation;
import com.auca.taxpayment.TaxPayment;
import com.auca.taxrefund.TaxRefund;
import com.auca.taxtype.TaxType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    

    static List<IndividualTaxPayer> individualTaxPayers = new ArrayList<>();
    static List<CorporateTaxPayer> corporateTaxPayers = new ArrayList<>();
    static List<RevenueOfficer> revenueOfficers = new ArrayList<>();
    static List<TaxType> taxTypes = new ArrayList<>();
    static List<TaxObligation> taxObligations = new ArrayList<>();
    static List<TaxDeclaration> taxDeclarations = new ArrayList<>();
    static List<TaxAssessment> taxAssessments = new ArrayList<>();
    static List<TaxPayment> taxPayments = new ArrayList<>();
    static List<Penality> penalties = new ArrayList<>();
    static List<TaxRefund> taxRefunds = new ArrayList<>();
    static List<TaxClearance> taxClearances = new ArrayList<>();

    public static void main(String[] args) {

        initializeSampleData();
        
        while(true){
            System.out.println("\n==========TAX ADMINISTRATION MANAGEMENT =========");
            System.out.println("1.Register Individual Taxpayer    12. Record Tax Payment ");
            System.out.println("2.Register Corporate Taxpayer     13.Calculate/Record Penalty");
            System.out.println("3.Register Revenue Officer        14.Request / Approve Refund");
            System.out.println("4.Register Tax Type               15.Request / Issue Tax Clearance");
            System.out.println("5.Create Tax Obligation           16.Search Record by Id / TIN");
            System.out.println("6.File Tax Declaration            17.Update Eligible Record");
            System.out.println("7.Assess Declaration              18.View Taxpayer Statement");
            System.out.println("8.Confirm Assessment              19.View Outstanding Balances");
            System.out.println("9. View All Records               20.View Tax Reports");
            System.out.println("10.View Declaration History       21.Demonstrate Polymorphism ");
            System.out.println("11.View Assessment History        0.Exit ");
            System.out.print("Select your Option: ");

            String choice = sc.nextLine();

            switch(choice){
                case "1":
                    registerIndividualTaxpayer();
                    break;
                case "2":
                    registerCorporateTaxpayer();
                    break;
                case "3":
                    registerRevenueOfficer();
                    break;
                case "4":
                    registerTaxType();
                    break;
                case "5":
                    createTaxObligation();
                    break;
                case "6":
                    fileTaxDeclaration();
                    break;
                case "7":
                    assessDeclaration();
                    break;
                case "8":
                    confirmAssessment();
                    break;
                case "9":
                    viewAllRecords();
                    break;
                case "10":
                    viewDeclarationHistory();
                    break;
                case "11":
                    viewAssessmentHistory();
                    break;
                case "12":
                    recordTaxPayment();
                    break;
                case "13":
                    calculateRecordPenalty();
                    break;
                case "14":
                    requestApproveRefund();
                    break;
                case "15":
                    requestIssueTaxClearance();
                    break;
                case "16":
                    searchRecordByIdOrTIN();
                    break;
                case "17":
                    updateEligibleRecord();
                    break;
                case "18":
                    viewTaxpayerStatement();
                    break;
                case "19":
                    viewOutstandingBalances();
                    break;
                case "20":
                    viewTaxReports();
                    break;
                case "21":
                    demonstratePolymorphism();
                    break;
                case "0":
                    System.out.println("Exiting... Thank you!");
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void registerIndividualTaxpayer() {
        System.out.println("\n=== REGISTER INDIVIDUAL TAXPAYER ===");
        System.out.println("Enter party ID:");
        String partyId = sc.nextLine();
        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();
        System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
        LocalDate dob = LocalDate.parse(sc.nextLine());
        System.out.print("Enter TIN: ");
        String tin = sc.nextLine();
        System.out.print("Enter National ID: ");
        String nationalId = sc.nextLine();
        System.out.print("Enter Occupation: ");
        String occupation = sc.nextLine();
        System.out.print("Enter District: ");
        String district = sc.nextLine();
        System.out.print("Enter Sector: ");
        String sector = sc.nextLine();
        
        IndividualTaxPayer taxpayer = new IndividualTaxPayer(
            partyId, firstName, lastName, email, phone, dob, tin, 
            LocalDate.now(), "ACTIVE", district, sector, "Kigali Tax Office",
            nationalId, occupation, null, null, null, true
        );
        
        individualTaxPayers.add(taxpayer);
        System.out.println(" Individual Taxpayer registered successfully!");
        taxpayer.printDetails();
    }

    private static void registerCorporateTaxpayer() {
        System.out.println("\n=== REGISTER CORPORATE TAXPAYER ===");
        System.out.print("Enter Party ID: ");
        String partyId = sc.nextLine();
        System.out.print("Enter Company Name: ");
        String companyName = sc.nextLine();
        System.out.print("Enter Legal Name: ");
        String legalName = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();
        System.out.print("Enter TIN: ");
        String tin = sc.nextLine();
        System.out.print("Enter Company Registration No: ");
        String regNo = sc.nextLine();
        System.out.print("Enter Business Sector: ");
        String sector = sc.nextLine();
        System.out.print("Enter District: ");
        String district = sc.nextLine();
        
        CorporateTaxPayer taxpayer = new CorporateTaxPayer(
            partyId, companyName, legalName, email, phone, LocalDate.now(), tin,
            LocalDate.now(), "ACTIVE", district, sector, "Kigali Tax Office",
            regNo, legalName, LocalDate.now(), sector, companyName, BigDecimal.ZERO
        );
        
        corporateTaxPayers.add(taxpayer);
        System.out.println("✓ Corporate Taxpayer registered successfully!");
        taxpayer.printDetails();
    }

    private static void registerRevenueOfficer() {
        System.out.println("\n=== REGISTER REVENUE OFFICER ===");
        System.out.print("Enter Party ID: ");
        String partyId = sc.nextLine();
        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Staff Number: ");
        String staffNo = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Role: ");
        String role = sc.nextLine();
        System.out.print("Enter Approval Limit: ");
        BigDecimal limit = new BigDecimal(sc.nextLine());
        
        RevenueOfficer officer = new RevenueOfficer(
            partyId, firstName, lastName, email, phone, LocalDate.now(),
            staffNo, dept, role, LocalDate.now(), limit, true
        );
        
        revenueOfficers.add(officer);
        System.out.println("✓ Revenue Officer registered successfully!");
        officer.printDetails();
    }

    private static void registerTaxType() {
        System.out.println("\n=== REGISTER TAX TYPE ===");
        System.out.print("Enter Tax Type ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Tax Code: ");
        String code = sc.nextLine();
        System.out.print("Enter Tax Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Tax Rate (%): ");
        BigDecimal rate = new BigDecimal(sc.nextLine());
        System.out.print("Enter Filing Frequency (Monthly/Quarterly/Annual): ");
        String frequency = sc.nextLine();
        
        TaxType taxType = new TaxType(id, code, name, rate, frequency, true);
        taxTypes.add(taxType);
        System.out.println("✓ Tax Type registered successfully!");
        taxType.printDetails();
    }

    private static void createTaxObligation() {
        System.out.println("\n=== CREATE TAX OBLIGATION ===");
        
        if (getAllTaxpayers().isEmpty() || taxTypes.isEmpty()) {
            System.out.println("Please register taxpayers and tax types first!");
            return;
        }
        
        System.out.print("Enter Obligation ID: ");
        String id = sc.nextLine();
        
        System.out.println("\nSelect Taxpayer:");
        List<RegisteredTaxPayer> taxpayers = getAllTaxpayers();
        for (int i = 0; i < taxpayers.size(); i++) {
            System.out.println((i+1) + ". " + taxpayers.get(i).getDisplayName() + " - TIN: " + taxpayers.get(i).getTin());
        }
        int tpIndex = Integer.parseInt(sc.nextLine()) - 1;
        
        System.out.println("\nSelect Tax Type:");
        for (int i = 0; i < taxTypes.size(); i++) {
            System.out.println((i+1) + ". " + taxTypes.get(i).getTaxName());
        }
        int ttIndex = Integer.parseInt(sc.nextLine()) - 1;
        
        System.out.print("Enter Period Start (YYYY-MM-DD): ");
        LocalDate start = LocalDate.parse(sc.nextLine());
        System.out.print("Enter Period End (YYYY-MM-DD): ");
        LocalDate end = LocalDate.parse(sc.nextLine());
        System.out.print("Enter Due Date (YYYY-MM-DD): ");
        LocalDate due = LocalDate.parse(sc.nextLine());
        
        TaxObligation obligation = new TaxObligation(id, taxpayers.get(tpIndex), 
                                                     taxTypes.get(ttIndex), start, end, due);
        taxObligations.add(obligation);
        System.out.println("✓ Tax Obligation created successfully!");
        obligation.printDetails();
    }

    private static void fileTaxDeclaration() {
        System.out.println("\n=== FILE TAX DECLARATION ===");
        
        if (taxObligations.isEmpty()) {
            System.out.println("No tax obligations available. Create obligations first!");
            return;
        }
        
        System.out.print("Enter Declaration ID: ");
        String id = sc.nextLine();
        
        System.out.println("\nSelect Tax Obligation:");
        for (int i = 0; i < taxObligations.size(); i++) {
            System.out.println((i+1) + ". " + taxObligations.get(i).getObligationId() + 
                             " - " + taxObligations.get(i).getTaxPayer().getDisplayName());
        }
        int obIndex = Integer.parseInt(sc.nextLine()) - 1;
        
        System.out.print("Enter Taxable Amount: ");
        BigDecimal taxableAmt = new BigDecimal(sc.nextLine());
        
        TaxObligation obligation = taxObligations.get(obIndex);
        BigDecimal declaredTax = taxableAmt.multiply(obligation.getTaxType().getRate())
                                           .divide(new BigDecimal("100"));
        
        TaxDeclaration declaration = new TaxDeclaration(id, obligation, LocalDate.now(),
                                                       taxableAmt, declaredTax, "FILED");
        taxDeclarations.add(declaration);
        System.out.println("✓ Tax Declaration filed successfully!");
        declaration.printDetails();
    }

    private static void assessDeclaration() {
        System.out.println("\n=== ASSESS DECLARATION ===");
        
        if (taxDeclarations.isEmpty()) {
            System.out.println("No declarations available!");
            return;
        }
        
        System.out.println("\nSelect Declaration to Assess:");
        for (int i = 0; i < taxDeclarations.size(); i++) {
            TaxDeclaration d = taxDeclarations.get(i);
            System.out.println((i+1) + ". " + d.getDeclarationId() + " - " + d.getStatus());
        }
        int index = Integer.parseInt(sc.nextLine()) - 1;
        TaxDeclaration declaration = taxDeclarations.get(index);
        
        System.out.print("Enter Assessment ID: ");
        String assessId = sc.nextLine();
        System.out.print("Enter Assessed Tax Amount: ");
        BigDecimal assessedTax = new BigDecimal(sc.nextLine());
        System.out.print("Enter Adjustment Amount (0 if none): ");
        BigDecimal adjustment = new BigDecimal(sc.nextLine());
        
        TaxAssessment assessment = new TaxAssessment(assessId, declaration, assessedTax,
                                                     adjustment, LocalDate.now(), "ASSESSED");
        taxAssessments.add(assessment);
        declaration.setStatus("ASSESSED");
        System.out.println("✓ Declaration assessed successfully!");
        assessment.printDetails();
    }

    private static void confirmAssessment() {
        System.out.println("\n=== CONFIRM ASSESSMENT ===");
        
        if (taxAssessments.isEmpty()) {
            System.out.println("No assessments available!");
            return;
        }
        
        System.out.println("\nSelect Assessment to Confirm:");
        for (int i = 0; i < taxAssessments.size(); i++) {
            TaxAssessment a = taxAssessments.get(i);
            System.out.println((i+1) + ". " + a.getAssessmentId() + " - " + a.getStatus());
        }
        int index = Integer.parseInt(sc.nextLine()) - 1;
        TaxAssessment assessment = taxAssessments.get(index);
        
        assessment.setStatus("CONFIRMED");
        System.out.println("✓ Assessment confirmed successfully!");
        assessment.printDetails();
    }

    private static void viewAllRecords() {
        System.out.println("\n=== ALL RECORDS ===");
        System.out.println("\n--- Individual Taxpayers: " + individualTaxPayers.size() + " ---");
        individualTaxPayers.forEach(tp -> tp.getSummary());
        
        System.out.println("\n--- Corporate Taxpayers: " + corporateTaxPayers.size() + " ---");
        corporateTaxPayers.forEach(tp -> tp.getSummary());
        
        System.out.println("\n--- Revenue Officers: " + revenueOfficers.size() + " ---");
        revenueOfficers.forEach(ro -> ro.getSummary());
        
        System.out.println("\n--- Tax Types: " + taxTypes.size() + " ---");
        taxTypes.forEach(tt -> tt.getSummary());
        
        System.out.println("\n--- Tax Obligations: " + taxObligations.size() + " ---");
        taxObligations.forEach(to -> to.getSummary());
    }

    private static void viewDeclarationHistory() {
        System.out.println("\n=== DECLARATION HISTORY ===");
        if (taxDeclarations.isEmpty()) {
            System.out.println("No declarations found!");
            return;
        }
        taxDeclarations.forEach(TaxDeclaration::printDetails);
    }

    private static void viewAssessmentHistory() {
        System.out.println("\n=== ASSESSMENT HISTORY ===");
        if (taxAssessments.isEmpty()) {
            System.out.println("No assessments found!");
            return;
        }
        taxAssessments.forEach(TaxAssessment::printDetails);
    }

    private static void recordTaxPayment() {
        System.out.println("\n=== RECORD TAX PAYMENT ===");
        
        if (taxAssessments.isEmpty()) {
            System.out.println("No assessments available for payment!");
            return;
        }
        
        System.out.println("\nSelect Assessment to Pay:");
        for (int i = 0; i < taxAssessments.size(); i++) {
            TaxAssessment a = taxAssessments.get(i);
            System.out.println((i+1) + ". " + a.getAssessmentId() + " - Amount: " + a.getAssessedTax());
        }
        int index = Integer.parseInt(sc.nextLine()) - 1;
        TaxAssessment assessment = taxAssessments.get(index);
        
        System.out.print("Enter Payment ID: ");
        String payId = sc.nextLine();
        System.out.print("Enter Payment Reference: ");
        String ref = sc.nextLine();
        System.out.print("Enter Payment Amount: ");
        BigDecimal amount = new BigDecimal(sc.nextLine());
        System.out.print("Enter Payment Method (Cash/Card/Bank Transfer): ");
        String method = sc.nextLine();
        
        TaxPayment payment = new TaxPayment(payId, assessment, ref, amount, 
                                           LocalDate.now(), method);
        taxPayments.add(payment);
        System.out.println(" Tax Payment recorded successfully!");
        payment.printDetails();
    }

    private static void calculateRecordPenalty() {
        System.out.println("\n=== CALCULATE/RECORD PENALTY ===");
        
        if (taxObligations.isEmpty()) {
            System.out.println("No tax obligations available!");
            return;
        }
        
        System.out.println("\nSelect Tax Obligation for Penalty:");
        for (int i = 0; i < taxObligations.size(); i++) {
            TaxObligation o = taxObligations.get(i);
            System.out.println((i+1) + ". " + o.getObligationId() + " - Due: " + o.getDueDate());
        }
        int index = Integer.parseInt(sc.nextLine()) - 1;
        TaxObligation obligation = taxObligations.get(index);
        
        System.out.print("Enter Penalty ID: ");
        String penId = sc.nextLine();
        System.out.print("Enter Penalty Type (Late Filing/Late Payment): ");
        String type = sc.nextLine();
        System.out.print("Enter Base Amount: ");
        BigDecimal baseAmt = new BigDecimal(sc.nextLine());
        System.out.print("Enter Penalty Rate (%): ");
        BigDecimal rate = new BigDecimal(sc.nextLine());
        
        Penality penalty = new Penality(penId, obligation, type, baseAmt, rate, null);
        penalty.calculatePenality();
        penalties.add(penalty);
        System.out.println("✓ Penalty calculated and recorded successfully!");
        penalty.printDetails();
    }

    private static void requestApproveRefund() {
        System.out.println("\n=== REQUEST/APPROVE REFUND ===");
        
        List<RegisteredTaxPayer> taxpayers = getAllTaxpayers();
        if (taxpayers.isEmpty()) {
            System.out.println("No taxpayers available!");
            return;
        }
        
        System.out.print("Enter Refund ID: ");
        String refId = sc.nextLine();
        
        System.out.println("\nSelect Taxpayer:");
        for (int i = 0; i < taxpayers.size(); i++) {
            System.out.println((i+1) + ". " + taxpayers.get(i).getDisplayName());
        }
        int tpIndex = Integer.parseInt(sc.nextLine()) - 1;
        
        System.out.print("Enter Requested Refund Amount: ");
        BigDecimal amount = new BigDecimal(sc.nextLine());
        
        TaxRefund refund = new TaxRefund(refId, taxpayers.get(tpIndex), null, 
                                        amount, LocalDate.now(), "PENDING");
        taxRefunds.add(refund);
        System.out.println("✓ Refund request created successfully!");
        refund.printDetails();
        
        System.out.print("\nApprove this refund? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) {
            refund.setStatus("APPROVED");
            System.out.println("✓ Refund approved!");
        }
    }

    private static void requestIssueTaxClearance() {
        System.out.println("\n=== REQUEST/ISSUE TAX CLEARANCE ===");
        
        List<RegisteredTaxPayer> taxpayers = getAllTaxpayers();
        if (taxpayers.isEmpty() || revenueOfficers.isEmpty()) {
            System.out.println("Need taxpayers and revenue officers registered!");
            return;
        }
        
        System.out.print("Enter Clearance ID: ");
        String clearId = sc.nextLine();
        
        System.out.println("\nSelect Taxpayer:");
        for (int i = 0; i < taxpayers.size(); i++) {
            System.out.println((i+1) + ". " + taxpayers.get(i).getDisplayName());
        }
        int tpIndex = Integer.parseInt(sc.nextLine()) - 1;
        
        TaxClearance clearance = new TaxClearance(clearId, taxpayers.get(tpIndex),
                                                 LocalDate.now(), null, "REQUESTED", null);
        taxClearances.add(clearance);
        System.out.println("✓ Tax Clearance requested!");
        
        System.out.print("\nIssue this clearance? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) {
            clearance.setStatus("ISSUED");
            clearance.setExpiryDate(LocalDate.now().plusYears(1));
            clearance.setApprovedBy(revenueOfficers.get(0));
            System.out.println("✓ Tax Clearance issued!");
            clearance.printDetails();
        }
    }

    private static void searchRecordByIdOrTIN() {
        System.out.println("\n=== SEARCH RECORD ===");
        System.out.print("Enter ID or TIN to search: ");
        String search = sc.nextLine();
        
        boolean found = false;
        
        for (IndividualTaxPayer tp : individualTaxPayers) {
            if (tp.getId().equals(search) || tp.getTin().equals(search)) {
                tp.printDetails();
                found = true;
            }
        }
        
        for (CorporateTaxPayer tp : corporateTaxPayers) {
            if (tp.getId().equals(search) || tp.getTin().equals(search)) {
                tp.printDetails();
                found = true;
            }
        }
        
        for (RevenueOfficer ro : revenueOfficers) {
            if (ro.getId().equals(search) || ro.getStaffNumber().equals(search)) {
                ro.printDetails();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No record found with ID/TIN: " + search);
        }
    }

    private static void updateEligibleRecord() {
        System.out.println("\n=== UPDATE RECORD ===");
        System.out.println("1. Update Taxpayer Email");
        System.out.println("2. Update Taxpayer Phone");
        System.out.println("3. Update Taxpayer Status");
        System.out.print("Choose option: ");
        String option = sc.nextLine();
        
        System.out.print("Enter TIN: ");
        String tin = sc.nextLine();
        
        RegisteredTaxPayer taxpayer = findTaxpayerByTIN(tin);
        if (taxpayer == null) {
            System.out.println("Taxpayer not found!");
            return;
        }
        
        switch(option) {
            case "1":
                System.out.print("Enter new email: ");
                taxpayer.setEmail(sc.nextLine());
                break;
            case "2":
                System.out.print("Enter new phone: ");
                taxpayer.setPhoneNumber(sc.nextLine());
                break;
            case "3":
                System.out.print("Enter new status: ");
                taxpayer.setTaxpayerStatus(sc.nextLine());
                break;
        }
        System.out.println("✓ Record updated successfully!");
        taxpayer.printDetails();
    }

    private static void viewTaxpayerStatement() {
        System.out.println("\n=== TAXPAYER STATEMENT ===");
        System.out.print("Enter TIN: ");
        String tin = sc.nextLine();
        
        RegisteredTaxPayer taxpayer = findTaxpayerByTIN(tin);
        if (taxpayer == null) {
            System.out.println("Taxpayer not found!");
            return;
        }
        
        taxpayer.printDetails();
        
        System.out.println("\n--- Obligations ---");
        taxObligations.stream()
            .filter(o -> o.getTaxPayer().getTin().equals(tin))
            .forEach(TaxObligation::getSummary);
            
        System.out.println("\n--- Declarations ---");
        taxDeclarations.stream()
            .filter(d -> d.getObligation().getTaxPayer().getTin().equals(tin))
            .forEach(TaxDeclaration::getSummary);
            
        System.out.println("\n--- Payments ---");
        taxPayments.stream()
            .filter(p -> p.getAssessment().getDeclaration().getObligation()
                        .getTaxPayer().getTin().equals(tin))
            .forEach(TaxPayment::getSummary);
    }

    private static void viewOutstandingBalances() {
        System.out.println("\n=== OUTSTANDING BALANCES ===");
        
        for (TaxAssessment assessment : taxAssessments) {
            if ("CONFIRMED".equals(assessment.getStatus()) || "PENDING_PAYMENT".equals(assessment.getStatus())) {
                BigDecimal assessedAmount = assessment.getAssessedTax();
                BigDecimal paidAmount = taxPayments.stream()
                    .filter(p -> p.getAssessment().getAssessmentId().equals(assessment.getAssessmentId()))
                    .map(TaxPayment::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                    
                BigDecimal outstanding = assessedAmount.subtract(paidAmount);
                
                if (outstanding.compareTo(BigDecimal.ZERO) > 0) {
                    System.out.println("\nTaxpayer: " + assessment.getDeclaration().getObligation()
                                      .getTaxPayer().getDisplayName());
                    System.out.println("Assessment: " + assessment.getAssessmentId());
                    System.out.println("Assessed Amount: " + assessedAmount);
                    System.out.println("Paid Amount: " + paidAmount);
                    System.out.println("Outstanding Balance: " + outstanding);
                    System.out.println("---");
                }
            }
        }
    }

    private static void viewTaxReports() {
        System.out.println("\n=== TAX REPORTS ===");
        
        BigDecimal totalCollected = taxPayments.stream()
            .map(TaxPayment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
            
        BigDecimal totalPenalties = penalties.stream()
            .map(Penality::getPenalityAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
            
        System.out.println("Total Taxpayers: " + (individualTaxPayers.size() + corporateTaxPayers.size()));
        System.out.println("Total Obligations: " + taxObligations.size());
        System.out.println("Total Declarations: " + taxDeclarations.size());
        System.out.println("Total Assessments: " + taxAssessments.size());
        System.out.println("Total Payments: " + taxPayments.size());
        System.out.println("Total Tax Collected: " + totalCollected);
        System.out.println("Total Penalties: " + totalPenalties);
        System.out.println("Total Refunds Requested: " + taxRefunds.size());
        System.out.println("Total Clearances: " + taxClearances.size());
    }

    private static void demonstratePolymorphism() {
        System.out.println("\n=== DEMONSTRATE POLYMORPHISM ===");
        System.out.println("\nDemonstrating Interface Polymorphism (Identifiable):");
        
        List<Identifiable> identifiables = new ArrayList<>();
        identifiables.addAll(individualTaxPayers);
        identifiables.addAll(corporateTaxPayers);
        identifiables.addAll(revenueOfficers);
        identifiables.addAll(taxTypes);
        identifiables.addAll(taxObligations);
        
        System.out.println("\nCalling getId() and getDisplayName() on different objects:");
        for (Identifiable item : identifiables) {
            System.out.println("ID: " + item.getId() + " | Display: " + item.getDisplayName() + 
                             " | Active: " + item.isActive());
        }
        
        System.out.println("\n\nDemonstrating Inheritance Polymorphism (TaxParty):");
        List<TaxParty> parties = new ArrayList<>();
        parties.addAll(individualTaxPayers);
        parties.addAll(corporateTaxPayers);
        parties.addAll(revenueOfficers);
        
        System.out.println("\nCalling printDetails() on TaxParty references:");
        for (TaxParty party : parties) {
            party.getSummary();
        }
        
        System.out.println("\n\nDemonstrating Method Overriding:");
        if (!individualTaxPayers.isEmpty() && !corporateTaxPayers.isEmpty()) {
            System.out.println("\nIndividual Taxpayer Details:");
            individualTaxPayers.get(0).printDetails();
            
            System.out.println("\nCorporate Taxpayer Details:");
            corporateTaxPayers.get(0).printDetails();
        }
        
        System.out.println("\n✓ Polymorphism demonstration complete!");
    }


    private static List<RegisteredTaxPayer> getAllTaxpayers() {
        List<RegisteredTaxPayer> all = new ArrayList<>();
        all.addAll(individualTaxPayers);
        all.addAll(corporateTaxPayers);
        return all;
    }
    
    private static RegisteredTaxPayer findTaxpayerByTIN(String tin) {
        for (RegisteredTaxPayer tp : getAllTaxpayers()) {
            if (tp.getTin().equals(tin)) {
                return tp;
            }
        }
        return null;
    }
    
    private static void initializeSampleData() {

        IndividualTaxPayer individual = new IndividualTaxPayer(
            "ITP001", "John", "Doe", "john.doe@email.com", "0788123456",
            LocalDate.of(1990, 5, 15), "100123456", LocalDate.now(), "ACTIVE",
            "Gasabo", "Remera", "Kigali Tax Office", "1199080012345678",
            "Software Developer", "Tech Solutions", LocalDate.of(2020, 1, 1),
            new BigDecimal("50000000"), true
        );
        individualTaxPayers.add(individual);
        

        CorporateTaxPayer corporate = new CorporateTaxPayer(
            "CTP001", "ABC", "ABC Ltd", "info@abc.com", "0788654321",
            LocalDate.of(2015, 3, 10), "200456789", LocalDate.of(2015, 3, 10),
            "ACTIVE", "Kicukiro", "Kicukiro", "Kigali Tax Office", "REG123456",
            "ABC Limited", LocalDate.of(2015, 3, 10), "Technology",
            "Jane Smith", new BigDecimal("200000000")
        );
        corporateTaxPayers.add(corporate);
        

        RevenueOfficer officer = new RevenueOfficer(
            "RO001", "Alice", "Manager", "alice@rra.gov.rw", "0788999888",
            LocalDate.of(1985, 7, 20), "STAFF001", "Assessment", "Senior Officer",
            LocalDate.of(2010, 6, 1), new BigDecimal("100000000"), true
        );
        revenueOfficers.add(officer);
        

        TaxType vatType = new TaxType("TT001", "VAT", "Value Added Tax", 
                                      new BigDecimal("18"), "Monthly", true);
        taxTypes.add(vatType);
        
        System.out.println(" Sample data initialized successfully!");
    }
}


