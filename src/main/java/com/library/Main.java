package com.library;

import com.library.model.Book;
import com.library.model.BookStatus;
import com.library.model.LoanRecord;
import com.library.model.Patron;
import com.library.repository.BookRepository;
import com.library.repository.PatronRepository;
import com.library.search.AuthorSearchStrategy;
import com.library.search.IsbnSearchStrategy;
import com.library.search.SearchStrategy;
import com.library.search.TitleSearchStrategy;
import com.library.service.LendingService;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // 1. Create repositories (in-memory storage)
        BookRepository bookRepository = new BookRepository();
        PatronRepository patronRepository = new PatronRepository();

        // 2. Seed sample books
        Book cleanCode = new Book("978-0132350884", "Clean Code", "Robert C. Martin", 2008);
        Book effectiveJava = new Book("978-0134685991", "Effective Java", "Joshua Bloch", 2018);
        Book ddd = new Book("978-0321125217", "Domain-Driven Design", "Eric Evans", 2003);

        bookRepository.save(cleanCode);
        bookRepository.save(effectiveJava);
        bookRepository.save(ddd);

        // 3. Seed sample patrons
        Patron alice = new Patron("P-101", "Alice Rivera", "alice@example.com");
        Patron bob = new Patron("P-102", "Bob Chen", "bob@example.com");

        patronRepository.save(alice);
        patronRepository.save(bob);

        // 4. Demonstrate polymorphic SearchStrategy usage
        List<Book> allBooks = bookRepository.findAll();
        printSearchResults("Title search for 'clean'", new TitleSearchStrategy(), allBooks, "clean");
        printSearchResults("Author search for 'bloch'", new AuthorSearchStrategy(), allBooks, "bloch");
        printSearchResults("ISBN search for '978-0321125217'", new IsbnSearchStrategy(), allBooks, "978-0321125217");

        // 5. Coordinate checkout and return through LendingService
        LendingService lendingService = new LendingService(bookRepository, patronRepository);

        LocalDate checkoutDate = LocalDate.of(2026, 12, 1);
        LoanRecord aliceLoan = lendingService.checkoutBook("978-0132350884", "P-101", checkoutDate);
        System.out.println("\nChecked out ISBN: " + aliceLoan.getBookIsbn()
                + " (" + cleanCode.getTitle() + ") to Patron ID: "
                + aliceLoan.getPatronId() + " (" + alice.getName() + ")");

        // Check inventory counts by status
        System.out.println("Available books: " + bookRepository.findByStatus(BookStatus.AVAILABLE).size());
        System.out.println("Borrowed books: " + bookRepository.findByStatus(BookStatus.BORROWED).size());

        // Verify the double-checkout guard
        try {
            lendingService.checkoutBook("978-0132350884", "P-102", checkoutDate);
        } catch (IllegalStateException ex) {
            System.out.println("Expected guard triggered: " + ex.getMessage());
        }

        // Return the book and inspect Alice's borrowing history
        lendingService.returnBook(aliceLoan, LocalDate.of(2026, 12, 15));
        System.out.println("Returned on: " + aliceLoan.getReturnDate()
                + " | Status now: " + cleanCode.getStatus());
        System.out.println("Alice loan count: " + alice.getBorrowingHistory().size());
    }

    private static void printSearchResults(
            String label,
            SearchStrategy strategy,
            List<Book> catalog,
            String query
    ) {
        List<Book> results = strategy.search(catalog, query);
        System.out.println(label + " -> " + results.size() + " match(es):");
        for (Book book : results) {
            System.out.println("  - " + book.getTitle() + " (" + book.getIsbn() + ")");
        }
    }
}