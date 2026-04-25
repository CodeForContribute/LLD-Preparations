package lld.stackoverflow;

public class User {
    private final String id;
    private final String username;
    private int reputation;

    public User(String id, String username) {
        this.id = id;
        this.username = username;
        this.reputation = 0;
    }

    public void addReputation(int points) { reputation += points; }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public int getReputation() { return reputation; }
}
