package lld.socialmedia;

public class Comment {
    private final String id;
    private final String authorId;
    private final String content;

    public Comment(String id, String authorId, String content) {
        this.id = id;
        this.authorId = authorId;
        this.content = content;
    }

    public String getId() { return id; }
    public String getAuthorId() { return authorId; }
    public String getContent() { return content; }
}
