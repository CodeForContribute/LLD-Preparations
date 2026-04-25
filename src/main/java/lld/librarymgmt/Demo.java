package lld.librarymgmt;

import java.util.List;

/**
 * LIBRARY MANAGEMENT SYSTEM - Asked by: Amazon, Google
 *
 * APPROACH:
 * 1. Core entities: Book (with copy count), Member (with borrow limit), BorrowRecord
 * 2. Library class manages books, members, and borrow/return operations
 * 3. Strategy pattern for search (by title, author, ISBN)
 * 4. BorrowRecord tracks due dates and overdue status
 * 5. Member has max borrow limit (configurable)
 *
 * KEY DESIGN DECISIONS:
 * - Book tracks available copies (not individual physical copies) for simplicity
 * - BorrowRecord is the join between Book and Member with temporal data
 * - Search is pluggable via SearchStrategy interface
 * - Validation at Library level (single responsibility for business rules)
 *
 * DESIGN PATTERNS: Strategy (search), Observer (can add for notifications)
 */
public class Demo {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("ISBN-001", "Clean Code", "Robert Martin", 3));
        library.addBook(new Book("ISBN-002", "Design Patterns", "Gang of Four", 2));
        library.addBook(new Book("ISBN-003", "Clean Architecture", "Robert Martin", 1));

        library.registerMember(new Member("M1", "Alice"));
        library.registerMember(new Member("M2", "Bob"));

        library.borrowBook("M1", "ISBN-001");
        library.borrowBook("M2", "ISBN-001");
        library.borrowBook("M1", "ISBN-002");

        library.returnBook("M1", "ISBN-001");

        System.out.println("\n--- Search by author 'Robert' ---");
        List<Book> results = library.search(new AuthorSearchStrategy(), "Robert");
        results.forEach(b -> System.out.println("Found: " + b.getTitle() + " (available: " + b.getAvailableCopies() + ")"));

        System.out.println("\n--- Search by title 'Clean' ---");
        results = library.search(new TitleSearchStrategy(), "Clean");
        results.forEach(b -> System.out.println("Found: " + b.getTitle()));

        System.out.println("\n--- Waitlist demo (only 1 copy of ISBN-003) ---");
        library.registerMember(new Member("M3", "Carol"));
        library.borrowBook("M1", "ISBN-003"); // gets it
        library.borrowBook("M2", "ISBN-003"); // waitlisted
        library.borrowBook("M3", "ISBN-003"); // waitlisted
        library.returnBook("M1", "ISBN-003"); // Carol/Bob get notified FIFO
    }
}
