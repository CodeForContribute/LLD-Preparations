package lld.stackoverflow;

import java.util.ArrayList;
import java.util.List;

public class Answer extends Votable {
    private final List<Comment> comments;

    public Answer(String id, User author, String content) {
        super(id, author, content);
        this.comments = new ArrayList<>();
    }

    public void addComment(Comment comment) { comments.add(comment); }
    public List<Comment> getComments() { return comments; }
}
