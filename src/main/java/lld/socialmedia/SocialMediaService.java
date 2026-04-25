package lld.socialmedia;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class SocialMediaService {
    private final Map<String, User> users = new java.util.concurrent.ConcurrentHashMap<>();
    private FeedGenerator feedGenerator = new FeedGenerator.PullFeedGenerator(users);
    private final AtomicInteger idCounter = new AtomicInteger(0);

    public void registerUser(User user) { users.put(user.getId(), user); }

    /** Swap the feed strategy (pull vs push) at runtime. */
    public void setFeedGenerator(FeedGenerator generator) { this.feedGenerator = generator; }
    public FeedGenerator getFeedGenerator() { return feedGenerator; }
    public Map<String, User> getUsers() { return users; }

    public void follow(String followerId, String followeeId) {
        users.get(followerId).follow(followeeId);
        users.get(followeeId).addFollower(followerId);
        System.out.println(users.get(followerId).getUsername() + " followed " + users.get(followeeId).getUsername());
    }

    public void unfollow(String followerId, String followeeId) {
        users.get(followerId).unfollow(followeeId);
        users.get(followeeId).removeFollower(followerId);
    }

    public Post createPost(String userId, String content) {
        User user = users.get(userId);
        Post post = new Post("P-" + idCounter.incrementAndGet(), userId, content);
        user.addPost(post);
        feedGenerator.onPost(userId, post);
        System.out.println(user.getUsername() + " posted: \"" + content + "\"");
        return post;
    }

    /** Retweet: re-publishes the original post under the retweeter's identity. */
    public Post retweet(String userId, Post original) {
        User user = users.get(userId);
        // If the source is itself a retweet, point to the root original.
        String rootId = original.isRetweet() ? original.getRetweetOf() : original.getId();
        Post rt = new Post("P-" + idCounter.incrementAndGet(), userId,
                original.getContent(), rootId);
        user.addPost(rt);
        feedGenerator.onPost(userId, rt);
        System.out.println(user.getUsername() + " retweeted post " + rootId);
        return rt;
    }

    public void likePost(String userId, Post post) {
        if (post.like(userId)) {
            System.out.println(users.get(userId).getUsername() + " liked post by "
                    + users.get(post.getAuthorId()).getUsername());
        }
    }

    public void commentOnPost(String userId, Post post, String content) {
        Comment comment = new Comment("C-" + idCounter.incrementAndGet(), userId, content);
        post.addComment(comment);
        System.out.println(users.get(userId).getUsername() + " commented: \"" + content + "\"");
    }

    public List<Post> getFeed(String userId, int limit) {
        return feedGenerator.generateFeed(userId, limit);
    }

    public void showFeed(String userId) {
        User user = users.get(userId);
        System.out.println("\n--- Feed for " + user.getUsername() + " ---");
        List<Post> feed = getFeed(userId, 10);
        if (feed.isEmpty()) System.out.println("  (empty feed)");
        for (Post p : feed) {
            System.out.println("  @" + users.get(p.getAuthorId()).getUsername() + ": " + p.getContent()
                    + " [" + p.getLikeCount() + " likes, " + p.getComments().size() + " comments]");
        }
    }
}
