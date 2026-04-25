package lld.practice.cache;

import java.util.HashMap;
import java.util.Map;

/*
 * Design a LRU cache, it has a fixed cap. when u access a key, it becomes the most recently used.
 * When the cache is full and u insert a new key, the least recently used key gets evicted. Both get() and put() should
 * be O(1) time complexity.
 *
 * requirements
 *   - Operations - get(key) , put(key) both O(1)
 *   - Cap - fixed at creation time
 *   - Eviction - LRU - which ds gives O(1) eviction.
 *   - Thread Safety - Concurrent Process.
 *   - Can handle null values.
 *   - Generic Types - should work for any key-value types.
 *
 * */
public class LRUCache<K, V> {
    /*
    * Key Design Decisions
        What data structure gives O(1) for both access and ordering? (HashMap + Doubly Linked List)
        Why not just a LinkedHashMap? (Understand the internals!)
        How do you move a node to the head on access? (Pointer manipulation)
        How do you evict from the tail when full?

        The Trick (think about this!)
        HashMap alone: O(1) lookup, but no ordering
        LinkedList alone: ordering, but O(N) lookup
        Combined: HashMap points to LinkedList nodes -> O(1) for everything!

        Patterns to Consider
        Proxy - cache as a proxy for expensive data source
    *
    * */

    private final int capacity;
    private final Map<K, Node<K, V>> map;
    private final Node<K, V> head;
    private final Node<K, V> tail;

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> prev;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node<>(null, null);
        this.tail = new Node<>(null, null);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    public V get(K key) {
        Node<K, V> node = map.get(key);
        if (node == null) return null;
        moveToFront(node);
        return node.value;
    }

    public void put(K key, V value) {
        // first check if there is a node existing
        Node<K, V> existing = map.get(key);
        // if it exists updates it value and moveToFront
        if (existing != null) {
            existing.value = value;
            moveToFront(existing);
            return;
        }
        // if this is a new key, check if the size of map is > cap or <= cap
        if (map.size() > this.capacity) {
            evictLRU();
        }
        // add this new node at front
        Node<K, V> newNode = new Node<>(key, value);
        addToFront(newNode);
        map.put(key, newNode);
    }

    private void moveToFront(Node<K, V> node) {
        removeNode(node);
        addToFront(node);
    }

    private void removeNode(Node<K, V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToFront(Node<K, V> node) {
        node.next = this.head.next;
        node.prev = this.head;
        this.head.next.prev = node;
        this.head.next = node;
    }

    private void evictLRU() {
        // delete the prev of tail for extra size
        Node<K, V> lru = this.tail.prev;
        if (lru == head) return;
        removeNode(lru);
        // delete the key from the map as well.
        map.remove(lru.key);
        System.out.println("  Evicted: " + lru.key);

    }
}
