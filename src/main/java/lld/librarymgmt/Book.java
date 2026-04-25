package lld.librarymgmt;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private int totalCopies;
    private int availableCopies;

    public Book(String isbn, String title, String author, int copies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.totalCopies = copies;
        this.availableCopies = copies;
    }

    public boolean isAvailable() { return availableCopies > 0; }
    public void borrowCopy() {
        if (availableCopies <= 0) throw new IllegalStateException("No copies available");
        availableCopies--;
    }
    public void returnCopy() {
        if (availableCopies >= totalCopies) throw new IllegalStateException("All copies already returned");
        availableCopies++;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getAvailableCopies() { return availableCopies; }
}
