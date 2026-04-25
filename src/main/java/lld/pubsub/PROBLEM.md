# Design a Pub-Sub Messaging System

## Interviewer Prompt

> "Design a publish-subscribe messaging system. Publishers send messages to topics. Subscribers subscribe to topics and receive all messages published to those topics. A message published to a topic should be delivered to ALL subscribers of that topic. How would you design this?"

## Requirements to Clarify

1. **Topics**: Can subscribers subscribe to multiple topics?
2. **Delivery**: Push (broker sends to subscribers) or Pull (subscribers poll)?
3. **Ordering**: Are messages delivered in order?
4. **Persistence**: Are messages stored? Can a subscriber read old messages?
5. **Acknowledgment**: Does subscriber confirm receipt?
6. **Filtering**: Can subscribers filter messages within a topic?
7. **Concurrency**: Thread-safe message delivery?

## Key Design Decisions

- How do you manage the **topic -> subscribers** mapping?
- How do you **deliver messages** to all subscribers? (Iteration + callback)
- How do you handle **subscriber failures**? (Retry? Dead letter queue?)
- How do you make it **thread-safe** with concurrent publish/subscribe?

## Patterns to Consider

- **Observer** - the core pattern (pub-sub IS observer at scale)
- **Singleton** - message broker as a single coordination point

## Difficulty: Medium | Companies: Google, LinkedIn, Uber

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
