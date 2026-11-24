package com.auca.exceptions;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;


public class TaxSystemException {

    public static class TaxSystemBaseException extends Exception {
        public TaxSystemBaseException(String message) {
            super(message);
        }

        public TaxSystemBaseException(String message, Throwable cause) {
            super(message, cause);
        }
    }

   
    public static class ValidationException extends TaxSystemBaseException {
        public ValidationException(String message) {
            super("Validation Error: " + message);
        }
    }

  
    public static class TaxpayerException extends TaxSystemBaseException {
        public TaxpayerException(String message) {
            super("Taxpayer Error: " + message);
        }
    }

    
    public static class DeclarationException extends TaxSystemBaseException {
        public DeclarationException(String message) {
            super("Declaration Error: " + message);
        }
    }

   
    public static class AssessmentException extends TaxSystemBaseException {
        public AssessmentException(String message) {
            super("Assessment Error: " + message);
        }
    }

   
    public static class PaymentException extends TaxSystemBaseException {
        public PaymentException(String message) {
            super("Payment Error: " + message);
        }
    }

   
    public static class DataNotFoundException extends TaxSystemBaseException {
        public DataNotFoundException(String message) {
            super("Data Not Found: " + message);
        }
    }

  
    public static class InputException extends TaxSystemBaseException {
        public InputException(String message) {
            super("Input Error: " + message);
        }

        public InputException(String message, Throwable cause) {
            super("Input Error: " + message, cause);
        }
    }

   
    public static class DateParseException extends TaxSystemBaseException {
        public DateParseException(String message) {
            super("Date Parse Error: " + message);
        }

        public DateParseException(String message, Throwable cause) {
            super("Date Parse Error: " + message, cause);
        }
    }

    
    public static class NumberFormatException extends TaxSystemBaseException {
        public NumberFormatException(String message) {
            super("Number Format Error: " + message);
        }

        public NumberFormatException(String message, Throwable cause) {
            super("Number Format Error: " + message, cause);
        }
    }

  
    public static LocalDate parseDate(String dateStr, String fieldName) throws DateParseException {
        try {
            if (dateStr == null || dateStr.trim().isEmpty()) {
                throw new DateParseException(fieldName + " cannot be empty");
            }
            return LocalDate.parse(dateStr.trim());
        } catch (DateTimeParseException e) {
            throw new DateParseException(
                "Invalid date format for " + fieldName + ". Expected format: YYYY-MM-DD (e.g., 2024-01-15)", e);
        }
    }

   
    public static BigDecimal parseBigDecimal(String amountStr, String fieldName) throws NumberFormatException {
        try {
            if (amountStr == null || amountStr.trim().isEmpty()) {
                throw new NumberFormatException(fieldName + " cannot be empty");
            }
            BigDecimal value = new BigDecimal(amountStr.trim());
            if (value.compareTo(BigDecimal.ZERO) < 0) {
                throw new NumberFormatException(fieldName + " cannot be negative");
            }
            return value;
        } catch (java.lang.NumberFormatException e) {
            throw new NumberFormatException(
                "Invalid number format for " + fieldName + ". Please enter a valid decimal number", e);
        }
    }

   
    public static BigDecimal parsePositiveBigDecimal(String amountStr, String fieldName) throws NumberFormatException {
        BigDecimal value = parseBigDecimal(amountStr, fieldName);
        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new NumberFormatException(fieldName + " must be greater than zero");
        }
        return value;
    }

   
    public static int parseInteger(String intStr, String fieldName) throws NumberFormatException {
        try {
            if (intStr == null || intStr.trim().isEmpty()) {
                throw new NumberFormatException(fieldName + " cannot be empty");
            }
            return Integer.parseInt(intStr.trim());
        } catch (java.lang.NumberFormatException e) {
            throw new NumberFormatException(
                "Invalid number format for " + fieldName + ". Please enter a valid integer", e);
        }
    }

    
    public static int parsePositiveInteger(String intStr, String fieldName) throws NumberFormatException {
        int value = parseInteger(intStr, fieldName);
        if (value <= 0) {
            throw new NumberFormatException(fieldName + " must be greater than zero");
        }
        return value;
    }

    public static void validateNotEmpty(String value, String fieldName) throws ValidationException {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException(fieldName + " cannot be empty");
        }
    }

   
    public static void validateEmail(String email) throws ValidationException {
        if (email == null || email.trim().isEmpty()) {
            throw new ValidationException("Email cannot be empty");
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new ValidationException("Invalid email format: " + email);
        }
    }

    public static void validatePhoneNumber(String phone) throws ValidationException {
        if (phone == null || phone.trim().isEmpty()) {
            throw new ValidationException("Phone number cannot be empty");
        }
        if (!phone.matches("^[0-9+\\-\\s()]+$")) {
            throw new ValidationException("Invalid phone number format: " + phone);
        }
    }

   
    public static void validateTIN(String tin) throws ValidationException {
        if (tin == null || tin.trim().isEmpty()) {
            throw new ValidationException("TIN cannot be empty");
        }
        if (!tin.matches("^[0-9]{9}$")) {
            throw new ValidationException("Invalid TIN format. TIN must be 9 digits: " + tin);
        }
    }

    
    public static void validateNationalId(String nationalId) throws ValidationException {
        if (nationalId == null || nationalId.trim().isEmpty()) {
            throw new ValidationException("National ID cannot be empty");
        }
        if (!nationalId.matches("^[0-9]{16}$")) {
            throw new ValidationException("Invalid National ID format. Must be 16 digits: " + nationalId);
        }
    }

    
    public static void validateNotFutureDate(LocalDate date, String fieldName) throws ValidationException {
        if (date.isAfter(LocalDate.now())) {
            throw new ValidationException(fieldName + " cannot be in the future");
        }
    }

    
    public static void validateFutureDate(LocalDate date, String fieldName) throws ValidationException {
        if (date.isBefore(LocalDate.now())) {
            throw new ValidationException(fieldName + " must be in the future");
        }
    }

   
    public static void validateDateRange(LocalDate startDate, LocalDate endDate) throws ValidationException {
        if (startDate.isAfter(endDate)) {
            throw new ValidationException("Start date cannot be after end date");
        }
    }

    
    public static void handleException(Exception e) {
        System.err.println("\n==========================================================");
        System.err.println("=                    ERROR OCCURRED                        =");
        System.err.println("============================================================");
        
        if (e instanceof TaxSystemBaseException) {
            System.err.println("Error: " + e.getMessage());
        } else if (e instanceof IllegalArgumentException) {
            System.err.println("Validation Error: " + e.getMessage());
        } else if (e instanceof InputMismatchException) {
            System.err.println("Input Error: Invalid input type. Please enter the correct data type.");
        } else if (e instanceof DateTimeParseException) {
            System.err.println("Date Format Error: Invalid date format. Expected format: YYYY-MM-DD");
        } else if (e instanceof java.lang.NumberFormatException) {
            System.err.println("Number Format Error: Please enter a valid number.");
        } else if (e instanceof NullPointerException) {
            System.err.println("System Error: A required value is missing.");
            System.err.println("Details: " + e.getMessage());
        } else {
            System.err.println("Unexpected Error: " + e.getClass().getSimpleName());
            System.err.println("Message: " + e.getMessage());
        }
        
        System.err.println("=======================================================");
        
        
    }

   
    public static void handleException(Exception e, String context) {
        System.err.println("\n=======================================================");
        System.err.println("=                    ERROR OCCURRED                       =");
        System.err.println("=======================================================");
        System.err.println("Context: " + context);
        System.err.println("Error: " + e.getMessage());
        System.err.println("=======================================================");
    }

   
    public static void displaySuccess(String message) {
        System.out.println("\n SUCCESS: " + message);
    }

  
    public static void displayInfo(String message) {
        System.out.println("\n INFO: " + message);
    }

  
    public static void displayWarning(String message) {
        System.out.println("\n WARNING: " + message);
    }


    public static int validateIndexSelection(String input, int maxSize, String listName) 
            throws NumberFormatException, ValidationException {
        int index = parsePositiveInteger(input, "Selection") - 1;
        if (index < 0 || index >= maxSize) {
            throw new ValidationException(
                "Invalid selection. Please choose a number between 1 and " + maxSize + " from the " + listName);
        }
        return index;
    }

    
    public static <T> T getFromList(java.util.List<T> list, int index, String listName) 
            throws DataNotFoundException {
        if (list == null || list.isEmpty()) {
            throw new DataNotFoundException("No " + listName + " available in the system");
        }
        if (index < 0 || index >= list.size()) {
            throw new DataNotFoundException("Invalid index for " + listName);
        }
        return list.get(index);
    }

   
    public static <T> void validateListNotEmpty(java.util.List<T> list, String listName) 
            throws DataNotFoundException {
        if (list == null || list.isEmpty()) {
            throw new DataNotFoundException("No " + listName + " found in the system. Please create one first.");
        }
    }
}
