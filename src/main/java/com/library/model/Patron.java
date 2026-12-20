package com.library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Patron {

    private final String patronID;
    private String name;
    private String email;
    private final List<LoanRecord> borrowingHistory;


    public Patron(String patronID,String name,String email){
        this.patronID = requireNonBlank(patronID, "Patron ID");
        this.name = requireNonBlank(name, "Name");
        this.email = email;
        this.borrowingHistory = new ArrayList<>();
    }

    public String getPatronID() {
        return patronID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }


    public void updateContactInfo(String name, String email){
        this.name = requireNonBlank(name, "Name");
        this.email= requireNonBlank(email,"Email");
    }

    public void  addLoanRecord(LoanRecord record) {
        Objects.requireNonNull(record,"Loan record must not be null" );
        borrowingHistory.add(record);
    }
    public List<LoanRecord> getBorrowingHistory() {
        return Collections.unmodifiableList(borrowingHistory) ;
    }
  private static String requireNonBlank(String value, String fieldName){
        if(value == null || value.isBlank()){
            throw new IllegalArgumentException(fieldName + "MUST NOT BE BLANK");
        }
       return value.trim();
  }

    private static String validateEmail(String email) {
        String cleaned = requireNonBlank(email, "Email");
        if (!cleaned.contains("@") || cleaned.startsWith("@") || cleaned.endsWith("@")) {
            throw new IllegalArgumentException("Invalid email address: " + email);
        }
        return cleaned;
    }
}

