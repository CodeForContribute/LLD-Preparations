package lld.librarymgmt;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BorrowRecord {
    /** $0.50 per day past due. */
    public static final double FINE_PER_DAY = 0.50;

    private final Book book;
    private final Member member;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public BorrowRecord(Book book, Member member, int borrowDays) {
        this.book = book;
        this.member = member;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(borrowDays);
    }

    /** Test/demo hook: allow back-dating the borrow for overdue simulation. */
    public BorrowRecord(Book book, Member member, LocalDate borrowDate, int borrowDays) {
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        this.dueDate = borrowDate.plusDays(borrowDays);
    }

    public void markReturned() { this.returnDate = LocalDate.now(); }
    public boolean isOverdue() {
        LocalDate asOf = returnDate != null ? returnDate : LocalDate.now();
        return asOf.isAfter(dueDate);
    }

    public double calculateFine() {
        LocalDate asOf = returnDate != null ? returnDate : LocalDate.now();
        long daysLate = ChronoUnit.DAYS.between(dueDate, asOf);
        return Math.max(0, daysLate * FINE_PER_DAY);
    }

    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getReturnDate() { return returnDate; }
}
