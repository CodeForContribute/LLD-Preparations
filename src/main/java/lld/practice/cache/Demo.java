package lld.practice.cache;

import lld.cache.LRUCache;

/*
 * LRU CACHE - Asked by: Amazon, Google, Meta, Microsoft
 *
 * Approach:
 *   1. HashMap for O(1) key lookup -> Node pointer
 *   2. DLL -> insertion/removal to track order
 *   3. Most recently used at head, LRU at tail.
 *   4. On get: move accessed node to head
 *   5. On put: add to head; if over cap, evict from map and tail.
 * KEY DESIGN DECISIONS:
 * - Dummy head/tail nodes eliminate null checks in list operations
 * - HashMap<Key, Node> gives O(1) access to any node in the list
 * - Node stores key so we can remove from map during eviction
 * - Generic types K, V for reusability
 * TIME COMPLEXITY: O(1) for both get and put
 * SPACE COMPLEXITY: O(capacity)
 *
 * DESIGN PATTERNS: Proxy (can wrap), Singleton (for global cache)
 * THIS IS THE #1 MOST ASKED LLD QUESTION AT FAANG
 */
public class Demo {
    public static void main(String[] args) {
        lld.cache.LRUCache<Integer, String> cache = new LRUCache<>(3);
        cache.put(1, "One");
        cache.put(2, "Two");
        cache.put(3, "Three");
        System.out.println("Get 1: " + cache.get(1)); // "One" - moves 1 to front
        System.out.println("Get 2: " + cache.get(2)); // "Two"

        cache.put(4, "Four"); // Evicts 3 (least recently used)
        System.out.println("Get 3: " + cache.get(3)); // null (evicted)
        System.out.println("Get 4: " + cache.get(4)); // "Four"

        cache.put(5, "Five"); // Evicts 1
        System.out.println("Get 1: " + cache.get(1)); // null (evicted)
        System.out.println("Get 2: " + cache.get(2)); // "Two" (still there)
        System.out.println("Cache size: " + cache.size());
    }
}
