package lld.stackoverflow;

import java.util.HashSet;
import java.util.Set;

public abstract class Votable {
    private final String id;
    private final User author;
    private String content;
    private final Set<String> upvoters = new HashSet<>();
    private final Set<String> downvoters = new HashSet<>();

    protected Votable(String id, User author, String content) {
        this.id = id;
        this.author = author;
        this.content = content;
    }

    public boolean upvote(User voter) {
        if (voter.getId().equals(author.getId())) return false;
        if (upvoters.contains(voter.getId())) return false;
        downvoters.remove(voter.getId());
        upvoters.add(voter.getId());
        author.addReputation(10);
        return true;
    }

    public boolean downvote(User voter) {
        if (voter.getId().equals(author.getId())) return false;
        if (downvoters.contains(voter.getId())) return false;
        upvoters.remove(voter.getId());
        downvoters.add(voter.getId());
        author.addReputation(-5);
        return true;
    }

    public int getScore() { return upvoters.size() - downvoters.size(); }

    public String getId() { return id; }
    public User getAuthor() { return author; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
