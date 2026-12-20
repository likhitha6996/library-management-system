package com.library.model;

import java.time.LocalDate;
import java.util.Objects;

public class LoanRecord {

    private final String bookIsbn;
    private final String patronId;
    private final LocalDate checkedOut;
    private LocalDate returnDate;

    public LoanRecord(String bookIsbn, String patronId, LocalDate checkedOut) {
        this.bookIsbn = requireNonBlank(bookIsbn, "Book ISBN");
        this.patronId = requireNonBlank(patronId, "Patron ID");
        this.checkedOut = Objects.requireNonNull(checkedOut, "Checkout date must not be null");
    }

    public String getBookIsbn() {
        return bookIsbn;
    }

    public String getPatronId() {
        return patronId;
    }

    public LocalDate getCheckedOut() {
        return checkedOut;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void markReturned(LocalDate returnDate) {
        Objects.requireNonNull(returnDate, "Return date must not be null");
        if (returnDate.isBefore(checkedOut)) {
            throw new IllegalArgumentException("Return date cannot be before checkout date");
        }
        if (this.returnDate != null) {
            throw new IllegalStateException("Book loan is already marked as returned");
        }
        this.returnDate = returnDate;
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value.trim();
    }
}