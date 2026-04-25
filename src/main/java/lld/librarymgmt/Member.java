package lld.librarymgmt;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private final String memberId;
    private final String name;
    private final List<BorrowRecord> borrowedBooks;
    private static final int MAX_BORROW_LIMIT = 5;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public boolean canBorrow() { return borrowedBooks.size() < MAX_BORROW_LIMIT; }
    public void addBorrowRecord(BorrowRecord record) { borrowedBooks.add(record); }
    public void removeBorrowRecord(BorrowRecord record) { borrowedBooks.remove(record); }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<BorrowRecord> getBorrowedBooks() { return borrowedBooks; }
}
