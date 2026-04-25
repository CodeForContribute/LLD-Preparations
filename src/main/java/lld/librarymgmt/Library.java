package lld.librarymgmt;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Library {
    private final Map<String, Book> books;
    private final Map<String, Member> members;
    private final List<BorrowRecord> records;
    /** FIFO waitlist per ISBN — next person in line gets the book when a copy is returned. */
    private final Map<String, Deque<String>> waitlists;
    private static final int BORROW_DAYS = 14;

    public Library() {
        this.books = new ConcurrentHashMap<>();
        this.members = new ConcurrentHashMap<>();
        this.records = Collections.synchronizedList(new ArrayList<>());
        this.waitlists = new ConcurrentHashMap<>();
    }

    public void addBook(Book book) { books.put(book.getIsbn(), book); }
    public void registerMember(Member member) { members.put(member.getMemberId(), member); }

    public synchronized BorrowRecord borrowBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);
        if (member == null) throw new IllegalArgumentException("Member not found");
        if (book == null) throw new IllegalArgumentException("Book not found");
        if (!member.canBorrow()) throw new IllegalStateException("Borrow limit reached");
        if (!book.isAvailable()) {
            // Auto-enqueue onto waitlist.
            waitlists.computeIfAbsent(isbn, k -> new ArrayDeque<>()).addLast(memberId);
            System.out.println(member.getName() + " waitlisted for '" + book.getTitle()
                    + "' (queue size: " + waitlists.get(isbn).size() + ")");
            return null;
        }

        book.borrowCopy();
        BorrowRecord record = new BorrowRecord(book, member, BORROW_DAYS);
        member.addBorrowRecord(record);
        records.add(record);
        System.out.println(member.getName() + " borrowed '" + book.getTitle() + "' (due: " + record.getDueDate() + ")");
        return record;
    }

    public synchronized void reserve(String memberId, String isbn) {
        waitlists.computeIfAbsent(isbn, k -> new ArrayDeque<>()).addLast(memberId);
        System.out.println(members.get(memberId).getName() + " reserved '"
                + books.get(isbn).getTitle() + "'");
    }

    public synchronized double returnBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        BorrowRecord record = member.getBorrowedBooks().stream()
                .filter(r -> r.getBook().getIsbn().equals(isbn))
                .findFirst().orElseThrow(() -> new IllegalStateException("No matching borrow record"));
        record.markReturned();
        record.getBook().returnCopy();
        member.removeBorrowRecord(record);

        double fine = record.calculateFine();
        if (fine > 0) {
            System.out.println(member.getName() + " returned '" + record.getBook().getTitle()
                    + "' LATE. Fine: $" + fine);
        } else {
            System.out.println(member.getName() + " returned '" + record.getBook().getTitle() + "'");
        }

        // Pop next from waitlist, if any.
        Deque<String> queue = waitlists.get(isbn);
        if (queue != null && !queue.isEmpty()) {
            String nextMemberId = queue.pollFirst();
            System.out.println("  Notifying waitlist: " + members.get(nextMemberId).getName()
                    + " can now borrow '" + record.getBook().getTitle() + "'");
        }
        return fine;
    }

    public List<Book> search(SearchStrategy strategy, String query) {
        return strategy.search(new ArrayList<>(books.values()), query);
    }

    public List<String> getWaitlist(String isbn) {
        Deque<String> queue = waitlists.get(isbn);
        return queue == null ? List.of() : new ArrayList<>(queue);
    }
}
