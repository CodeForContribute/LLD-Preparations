# Design a Social Media Platform

## Interviewer Prompt

> "Design a simplified social media platform like Twitter or Instagram. Users can create posts, follow other users, like posts, and comment on posts. Each user has a feed showing posts from people they follow, ordered by most recent first. How would you design this?"

## Requirements to Clarify

1. **Posts**: Text only? Images? Character limit?
2. **Feed**: Posts from followed users only? Algorithmic ranking or chronological?
3. **Follow**: Unidirectional (Twitter-style) or bidirectional (Facebook-style)?
4. **Likes**: Who liked a post? Like count? Unlike?
5. **Comments**: Nested comments? Flat comments?
6. **Notifications**: Notify when someone follows you, likes your post?
7. **Privacy**: Public/private accounts?

## Key Design Decisions

- How do you generate a user's **feed**? (Merge posts from followed users, sort by time)
- How do you model **follow relationships**? (Set of following/followers)
- How do you prevent **duplicate likes**? (Set of user IDs who liked)
- How do you handle **feed generation at scale**? (Fan-out on write vs fan-out on read)

## Patterns to Consider

- **Observer** - notify followers when new post is created
- **Strategy** - feed generation algorithm (chronological, algorithmic)

## Difficulty: Medium-Hard | Companies: Meta, Twitter, Google

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
