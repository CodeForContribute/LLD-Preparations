package lld.stackoverflow;

public class Comment {
    private final String id;
    private final User author;
    private final String content;

    public Comment(String id, User author, String content) {
        this.id = id;
        this.author = author;
        this.content = content;
    }

    public String getId() { return id; }
    public User getAuthor() { return author; }
    public String getContent() { return content; }
}
