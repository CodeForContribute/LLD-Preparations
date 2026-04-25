package lld.practice.hashmap;

/*
 * Implement a hashmap from scratch. it should support put(key,value)
 * , get(key) and remove(key) operations - all in O(1) average time.
 * Handles hash collisions. The map should automatically resize when the load factor exceeds
 * a threshold.Don't use any built-in-map implementations.
 *
 * requirements
 *  - Collision handling - Chaining ( linked list) ? / Open addressing(probing) ?
 *  - Hash function - Use Object.hashCode() ? Custom ?
 *  - Load factor : when to resize ( typically 0.75)
 *  - Resize - Double cap? rehash all entries
 *  - Null Keys - support null as key ? ( hashmap does, hashtable does not)
 *  - Generic types - support any key-val types ?
 *  - Thread safety - required ? ( ConcurrentHashMap Vs HashMap)
 * */

import java.util.Map;

/**
 * Custom HashMap implementation using array of linked list buckets.
 * Demonstrates: hashing, collision handling (chaining), dynamic resizing.
 */

    /*
    * hashing works -> hashCode() -> index via modulo
    * handle collision - chaining -> linked list at each bucket.
    * when and how to resize -> size/cap > load factor -> double and rehash
    * convert hashCode to bucket index -> Math.abs(hash) % cap.
    *
    *
    * Array of linked lists (buckets)
      Hash function maps key -> bucket index
      Collisions: multiple entries in same bucket (walk the list)
      Resize: create bigger array, rehash ALL existing entries
    * */
public class HashMapImpl<K, V> {
    // these values are standard in java lang for hashmap
    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;
    // array of linked lists - buckets
    private Node<K, V>[] buckets;
    private int size;

    public HashMapImpl() {
        this.buckets = new Node[DEFAULT_CAPACITY];
        this.size = 0;
    }

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public V get(K key) {
        // find the bucketIndex from the key
        int idx = getBucketIndex(key);
        // get the list stored at this index
        Node<K, V> current = buckets[idx];
        // traverse the list and check if it contains a key matching this key or not
        // if it is , then return value else return null;
        while (current != null) {
            if (keysEqual(current.key, key)) return current.value;
            current = current.next;
        }
        return null;
    }

    public void put(K key, V value) {
        int idx = getBucketIndex(key);
        Node<K, V> current = buckets[idx];
        // Check if key exists, update value
        while (current != null) {
            if (keysEqual(current.key, key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        // key does not exist, insert at the head of the bucket
        // insert at head of bucket
        Node<K, V> newNode = new Node<>(key, value);
        newNode.next = buckets[idx];
        buckets[idx] = newNode;
        size++;

        // check for resize here if yes, do the resize

        if ((float) size / buckets.length > LOAD_FACTOR) {
            resize();
        }
    }

    private void resize() {
        // will create another arr of double the existing max size(cap)
        // take all existing element from old buckets and keep adding it into new buckets
        // of this new arr.
        Node<K, V>[] oldBuckets = buckets;
        buckets = new Node[oldBuckets.length * 2];
        size = 0;
        // rehashing all the keys in the list as well.
        for (Node<K, V> head : oldBuckets) {
            Node<K, V> current = head;
            while (current != null) {
                put(current.key, current.value);
                current = current.next;
            }
        }
    }

    public V remove(K key) {
        int idx = getBucketIndex(key);
        Node<K, V> current = buckets[idx];
        Node<K, V> prev = null;
        while (current != null) {
            if (keysEqual(current.key, key)) {
                // this only happen if key is head
                // change the head to head.next
                if (prev == null) buckets[idx] = current.next;
                else prev.next = current.next;
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public int size() {
        return size;
    }

    private int getBucketIndex(K key) {
        if (key == null) return 0;
        return Math.abs(key.hashCode()) % buckets.length;
    }

    private boolean keysEqual(K k1, K k2) {
        if (k1 == null) return k2 == null;
        return k1.equals(k2);
    }

    public void printStats() {
        int maxChain = 0, usedBuckets = 0;
        for (Node<K, V> bucket : buckets) {
            if (bucket != null) {
                usedBuckets++;
                int cnt = 0;
                Node<K, V> current = bucket;
                while (current != null) {
                    cnt++;
                    current = current.next;
                }
                maxChain = Math.max(maxChain, cnt);
            }
        }
        System.out.println("Size: " + size + ", Buckets: " + buckets.length
                + ", Used: " + usedBuckets + ", Max chain: " + maxChain);
    }
}


