package com.library.service;

import com.library.model.Book;
import com.library.model.BookStatus;
import com.library.model.LoanRecord;
import com.library.model.Patron;
import com.library.repository.BookRepository;
import com.library.repository.PatronRepository;

import java.time.LocalDate;
import java.util.Objects;

public class LendingService {
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;

    public LendingService(BookRepository bookRepository, PatronRepository patronRepository) {
        this.bookRepository = Objects.requireNonNull(bookRepository, "BookRepository must not be null");
        this.patronRepository = Objects.requireNonNull(patronRepository, "PatronRepository must not be null");
    }

    public LoanRecord checkoutBook(String isbn, String patronId, LocalDate checkoutDate) {
        Objects.requireNonNull(checkoutDate, "Checkout date must not be null");

        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found for ISBN: " + isbn));

        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new IllegalArgumentException("Patron not found for ID: " + patronId));

        if (book.getStatus() != BookStatus.AVAILABLE) {
            throw new IllegalStateException("Book is not available for checkout: " + book.getIsbn());
        }

        book.markBorrowed();
        LoanRecord record = new LoanRecord(book.getIsbn(), patron.getPatronID(), checkoutDate);
        patron.addLoanRecord(record); // change to addLoanRecord if your Patron uses that name
        return record;
    }

    public void returnBook(LoanRecord record, LocalDate returnDate) {
        Objects.requireNonNull(record, "Loan record must not be null");
        Objects.requireNonNull(returnDate, "Return date must not be null");

        if (record.isReturned()) {
            throw new IllegalStateException("Loan record has already been returned");
        }

        Book book = bookRepository.findByIsbn(record.getBookIsbn())
                .orElseThrow(() -> new IllegalStateException("Book not found for ISBN: " + record.getBookIsbn()));

        record.markReturned(returnDate);
        book.markAvailable();
    }
}