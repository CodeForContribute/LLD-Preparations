package lld.socialmedia;

import java.time.LocalDateTime;
import java.util.*;

public class Post {
    private final String id;
    private final String authorId;
    private final String content;
    private final LocalDateTime timestamp;
    private final Set<String> likes;
    private final List<Comment> comments;
    /** Non-null if this post is a retweet; points to the original post id. */
    private final String retweetOf;

    public Post(String id, String authorId, String content) {
        this(id, authorId, content, null);
    }

    public Post(String id, String authorId, String content, String retweetOf) {
        this.id = id;
        this.authorId = authorId;
        this.content = content;
        this.timestamp = LocalDateTime.now();
        this.likes = Collections.newSetFromMap(new java.util.concurrent.ConcurrentHashMap<>());
        this.comments = new java.util.concurrent.CopyOnWriteArrayList<>();
        this.retweetOf = retweetOf;
    }

    public String getRetweetOf() { return retweetOf; }
    public boolean isRetweet() { return retweetOf != null; }

    public boolean like(String userId) { return likes.add(userId); }
    public boolean unlike(String userId) { return likes.remove(userId); }
    public void addComment(Comment comment) { comments.add(comment); }

    public String getId() { return id; }
    public String getAuthorId() { return authorId; }
    public String getContent() { return content; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public int getLikeCount() { return likes.size(); }
    public List<Comment> getComments() { return comments; }
}
