package lld.socialmedia;

/**
 * SOCIAL MEDIA (Twitter/Instagram) - Asked by: Meta, Twitter/X, Google, Amazon
 *
 * APPROACH:
 * 1. User has followers/following sets, posts list
 * 2. Post has likes (Set for dedup), comments, timestamp
 * 3. Feed generation: pull model - aggregate posts from followed users, sort by recency
 * 4. Follow/unfollow updates both sides (bidirectional relationship)
 *
 * KEY DESIGN DECISIONS:
 * - Pull-based feed: collect + sort on read (simpler, fine for moderate scale)
 * - Push-based feed (fan-out on write) is better for read-heavy at scale
 * - Set<String> for likes: prevents double-like, O(1) check
 * - LinkedHashSet for followers: preserves insertion order
 * - FeedGenerator as separate class: Strategy pattern, can swap algorithms
 *
 * SCALE DISCUSSION:
 * - Fan-out on write: pre-compute feeds when user posts (Twitter approach)
 * - Hybrid: fan-out for normal users, pull for celebrity users (> 1M followers)
 * - Feed cache with TTL for performance
 *
 * DESIGN PATTERNS: Strategy (feed generation), Observer (notifications), Mediator
 */
public class Demo {
    public static void main(String[] args) {
        SocialMediaService service = new SocialMediaService();
        service.registerUser(new User("U1", "alice"));
        service.registerUser(new User("U2", "bob"));
        service.registerUser(new User("U3", "charlie"));

        service.follow("U1", "U2"); // Alice follows Bob
        service.follow("U1", "U3"); // Alice follows Charlie
        service.follow("U2", "U1"); // Bob follows Alice

        Post p1 = service.createPost("U2", "Java design patterns are awesome!");
        Post p2 = service.createPost("U3", "Just solved the LRU cache problem");
        Post p3 = service.createPost("U1", "Preparing for FAANG interviews");

        service.likePost("U1", p1);
        service.likePost("U3", p1);
        service.likePost("U1", p2);

        service.commentOnPost("U1", p1, "Totally agree!");
        service.commentOnPost("U2", p2, "HashMap + DLL, right?");

        service.showFeed("U1"); // PULL model: Should see Bob's and Charlie's posts
        service.showFeed("U2"); // PULL model: Should see Alice's post

        // Switch to push/fan-out-on-write; inboxes populate as new posts are created.
        System.out.println("\n=== Switching to PUSH (fan-out on write) ===");
        service.setFeedGenerator(new FeedGenerator.PushFeedGenerator(service.getUsers()));
        service.createPost("U2", "Shipping push feed now!");
        service.createPost("U3", "Distributed systems ftw");
        service.showFeed("U1"); // PUSH model: inbox is pre-populated on write

        // Retweet: Bob retweets Charlie's post.
        System.out.println("\n=== Retweet ===");
        service.retweet("U2", p2);

        // Cursor-based pagination over alice's feed.
        System.out.println("\n=== Pagination (limit=2 per page) ===");
        FeedGenerator gen = service.getFeedGenerator();
        var page1 = gen.paginate("U1", null, 2);
        System.out.println("Page 1: " + page1.posts().size() + " posts, nextCursor=" + page1.nextCursor());
        page1.posts().forEach(p -> System.out.println("  " + p.getId() + " by " + p.getAuthorId()
                + (p.isRetweet() ? " (RT of " + p.getRetweetOf() + ")" : "")));
        var page2 = gen.paginate("U1", page1.nextCursor(), 2);
        System.out.println("Page 2: " + page2.posts().size() + " posts, nextCursor=" + page2.nextCursor());
        page2.posts().forEach(p -> System.out.println("  " + p.getId() + " by " + p.getAuthorId()));
    }
}
