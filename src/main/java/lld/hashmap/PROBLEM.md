# Implement a HashMap from Scratch

## Interviewer Prompt

> "Implement a HashMap from scratch. It should support put(key, value), get(key), and remove(key) operations - all in O(1) average time. Handle hash collisions. The map should automatically resize when the load factor exceeds a threshold. Don't use any built-in map implementations."

## Requirements to Clarify

1. **Collision handling**: Chaining (linked list)? Open addressing (probing)?
2. **Hash function**: Use Object.hashCode()? Custom?
3. **Load factor**: When to resize? (typically 0.75)
4. **Resize**: Double capacity? Rehash all entries?
5. **Null keys**: Support null as a key? (HashMap does, Hashtable doesn't)
6. **Generic types**: Support any key-value types?
7. **Thread safety**: Required? (ConcurrentHashMap vs HashMap)

## Key Design Decisions

- How does **hashing** work? (hashCode() -> index via modulo)
- How do you handle **collisions**? (Chaining = linked list at each bucket)
- When and how do you **resize**? (When size/capacity > load factor, double and rehash)
- How do you convert **hashCode to bucket index**? (Math.abs(hash) % capacity)

## The Trick

- Array of linked lists (buckets)
- Hash function maps key -> bucket index
- Collisions: multiple entries in same bucket (walk the list)
- Resize: create bigger array, rehash ALL existing entries

## Difficulty: Medium-Hard | Companies: Amazon, Google, Meta

---
*This tests your understanding of one of the most fundamental data structures. Implement it from scratch before looking at the solution.*
