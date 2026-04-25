package lld.socialmedia;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Strategy interface + two concrete implementations for timeline generation.
 *
 *   PULL  — gather posts on read. Cheap on write, O(F · P) on read.
 *           Good for users who rarely log in, or low-follow-count users.
 *
 *   PUSH  — fan-out on write: when an author posts, push the post into
 *           every follower's inbox. O(F) on write, O(1) on read.
 *           Breaks down for celebrities (1M followers → 1M inserts).
 *
 * Real systems (Twitter, Instagram) use a HYBRID: pull for celebrity
 * followees (to avoid write amplification) and push for everyone else.
 */
public abstract class FeedGenerator {
    protected final Map<String, User> users;

    protected FeedGenerator(Map<String, User> users) {
        this.users = users;
    }

    public abstract List<Post> generateFeed(String userId, int limit);

    /**
     * Cursor-based pagination: cursorPostId is the last post id returned in the
     * previous page; results are strictly older than that post's timestamp.
     * Pass null to get the first page.
     */
    public Page paginate(String userId, String cursorPostId, int limit) {
        List<Post> all = generateFeed(userId, Integer.MAX_VALUE);
        java.time.LocalDateTime cursorTs = null;
        if (cursorPostId != null) {
            cursorTs = all.stream().filter(p -> p.getId().equals(cursorPostId))
                    .findFirst().map(Post::getTimestamp).orElse(null);
        }
        List<Post> page = new java.util.ArrayList<>();
        for (Post p : all) {
            if (cursorTs != null && !p.getTimestamp().isBefore(cursorTs)) continue;
            page.add(p);
            if (page.size() == limit) break;
        }
        String nextCursor = page.isEmpty() ? null : page.get(page.size() - 1).getId();
        return new Page(page, nextCursor);
    }

    /** Hook invoked when a user posts; PUSH implementations fan out here. */
    public void onPost(String authorId, Post post) {}

    public record Page(List<Post> posts, String nextCursor) {}

    /** Pull model: aggregate posts from followed users at read time. */
    public static class PullFeedGenerator extends FeedGenerator {
        public PullFeedGenerator(Map<String, User> users) { super(users); }

        @Override
        public List<Post> generateFeed(String userId, int limit) {
            User user = users.get(userId);
            return user.getFollowing().stream()
                    .map(users::get)
                    .filter(Objects::nonNull)
                    .flatMap(u -> u.getPosts().stream())
                    .sorted(Comparator.comparing(Post::getTimestamp).reversed())
                    .limit(limit)
                    .collect(Collectors.toList());
        }
    }

    /** Push model: fan out on write into each follower's precomputed inbox. */
    public static class PushFeedGenerator extends FeedGenerator {
        private static final int INBOX_CAP = 500;
        private final Map<String, Deque<Post>> inboxes = new HashMap<>();

        public PushFeedGenerator(Map<String, User> users) { super(users); }

        @Override
        public void onPost(String authorId, Post post) {
            User author = users.get(authorId);
            if (author == null) return;
            for (String followerId : author.getFollowers()) {
                Deque<Post> inbox = inboxes.computeIfAbsent(followerId, k -> new ArrayDeque<>());
                inbox.addFirst(post);
                while (inbox.size() > INBOX_CAP) inbox.removeLast();
            }
        }

        @Override
        public List<Post> generateFeed(String userId, int limit) {
            Deque<Post> inbox = inboxes.getOrDefault(userId, new ArrayDeque<>());
            return inbox.stream().limit(limit).collect(Collectors.toList());
        }
    }
}
