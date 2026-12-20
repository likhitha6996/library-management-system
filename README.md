# Library Management System (Java)

A layered in-memory Library Management System written in Java, demonstrating OOP modeling, validation guards, `Optional` lookups, unmodifiable collection snapshots, the Strategy pattern for catalog search, and checkout/return workflow coordination.

## Project Structure

```text
src/main/java/com/library/
├── Main.java
├── model/
│   ├── Book.java
│   ├── BookStatus.java
│   ├── LoanRecord.java
│   └── Patron.java
├── repository/
│   ├── BookRepository.java
│   └── PatronRepository.java
├── search/
│   ├── SearchStrategy.java
│   ├── TitleSearchStrategy.java
│   ├── AuthorSearchStrategy.java
│   └── IsbnSearchStrategy.java
└── service/
    └── LendingService.java


Class Diagram

## Class Diagram

```mermaid
classDiagram
    class BookStatus {
        <<enumeration>>
        AVAILABLE
        BORROWED
    }

    class Book {
        -String isbn
        -String title
        -String author
        -int publicationYear
        -BookStatus status
        +getIsbn() String
        +getTitle() String
        +getAuthor() String
        +getPublicationYear() int
        +getStatus() BookStatus
        +updateDetails(title, author, publicationYear) void
        +markBorrowed() void
        +markAvailable() void
    }

    class Patron {
        -String patronID
        -String name
        -String email
        -List~LoanRecord~ borrowingHistory
        +getPatronID() String
        +getName() String
        +getEmail() String
        +updateContactInfo(name, email) void
        +addLoanRecord(record) void
        +getBorrowingHistory() List~LoanRecord~
    }

    class LoanRecord {
        -String bookIsbn
        -String patronId
        -LocalDate checkedOut
        -LocalDate returnDate
        +getBookIsbn() String
        +getPatronId() String
        +getCheckedOut() LocalDate
        +getReturnDate() LocalDate
        +isReturned() boolean
        +markReturned(returnDate) void
    }

    class BookRepository {
        -Map~String, Book~ booksByIsbn
        +save(book) void
        +findByIsbn(isbn) Optional~Book~
        +findByStatus(status) List~Book~
        +findAll() List~Book~
        +removeByIsbn(isbn) boolean
    }

    class PatronRepository {
        -Map~String, Patron~ patronsById
        +save(patron) void
        +findById(patronId) Optional~Patron~
        +existsById(patronId) boolean
        +findAll() List~Patron~
        +removeById(patronId) boolean
    }

    class SearchStrategy {
        <<interface>>
        +search(books, query) List~Book~
    }

    class TitleSearchStrategy {
        +search(books, query) List~Book~
    }

    class AuthorSearchStrategy {
        +search(books, query) List~Book~
    }

    class IsbnSearchStrategy {
        +search(books, query) List~Book~
    }

    class LendingService {
        -BookRepository bookRepository
        -PatronRepository patronRepository
        +checkoutBook(isbn, patronId, checkoutDate) LoanRecord
        +returnBook(record, returnDate) void
    }

    class Main {
<<<<<<< HEAD
        +main(args) void......
        .....
=======
        +main(args) void...
>>>>>>> main
    }

    Book --> BookStatus : uses
    Patron "1" o-- "*" LoanRecord : borrowingHistory
    BookRepository "1" o-- "*" Book : stores
    PatronRepository "1" o-- "*" Patron : stores
    SearchStrategy <|.. TitleSearchStrategy : implements
    SearchStrategy <|.. AuthorSearchStrategy : implements
    SearchStrategy <|.. IsbnSearchStrategy : implements
    LendingService --> BookRepository : uses
    LendingService --> PatronRepository : uses
    LendingService ..> LoanRecord : creates/updates
    Main --> BookRepository : wires
    Main --> PatronRepository : wires
    Main --> LendingService : runs
    Main ..> SearchStrategy : uses