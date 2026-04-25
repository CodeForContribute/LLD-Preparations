package lld.socialmedia;

import java.util.*;

public class User {
    private final String id;
    private final String username;
    private final Set<String> following;
    private final Set<String> followers;
    private final List<Post> posts;

    public User(String id, String username) {
        this.id = id;
        this.username = username;
        this.following = new LinkedHashSet<>();
        this.followers = new LinkedHashSet<>();
        this.posts = new ArrayList<>();
    }

    public void follow(String userId) { following.add(userId); }
    public void unfollow(String userId) { following.remove(userId); }
    public void addFollower(String userId) { followers.add(userId); }
    public void removeFollower(String userId) { followers.remove(userId); }
    public void addPost(Post post) { posts.add(post); }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public Set<String> getFollowing() { return following; }
    public Set<String> getFollowers() { return followers; }
    public List<Post> getPosts() { return posts; }
}
