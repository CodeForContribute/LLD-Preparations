# Design an LRU Cache

## Interviewer Prompt

> "Design a Least Recently Used (LRU) Cache. It has a fixed capacity. When you access a key, it becomes the most recently used. When the cache is full and you insert a new key, the least recently used key gets evicted. Both get() and put() should be O(1) time complexity. How would you implement this?"

## Requirements to Clarify

1. **Operations**: get(key) and put(key, value) - both O(1)?
2. **Capacity**: Fixed at creation time?
3. **Eviction**: LRU - which data structure gives O(1) eviction?
4. **Thread safety**: Concurrent access?
5. **Null values**: Can values be null?
6. **Generic types**: Should it work for any key-value types?

## Key Design Decisions

- What **data structure** gives O(1) for both access and ordering? (HashMap + Doubly Linked List)
- Why not just a LinkedHashMap? (Understand the internals!)
- How do you **move a node to the head** on access? (Pointer manipulation)
- How do you **evict from the tail** when full?

## The Trick (think about this!)

- HashMap alone: O(1) lookup, but no ordering
- LinkedList alone: ordering, but O(N) lookup
- **Combined**: HashMap points to LinkedList nodes -> O(1) for everything!

## Patterns to Consider

- **Proxy** - cache as a proxy for expensive data source

## Difficulty: Medium-Hard | Companies: Amazon, Google, Meta, Microsoft

---
*This is one of the most commonly asked LLD questions. Try to implement it from scratch before looking at the solution.*
