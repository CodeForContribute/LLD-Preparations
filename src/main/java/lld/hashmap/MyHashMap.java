package lld.hashmap;

/**
 * Custom HashMap implementation using array of linked list buckets.
 * Demonstrates: hashing, collision handling (chaining), dynamic resizing.
 */
public class MyHashMap<K, V> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Node<K, V>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        buckets = new Node[DEFAULT_CAPACITY];
        size = 0;
    }

    private static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private int getBucketIndex(K key) {
        if (key == null) return 0;
        // Math.floorMod handles Integer.MIN_VALUE correctly; Math.abs(MIN_VALUE) is negative.
        return Math.floorMod(key.hashCode(), buckets.length);
    }

    public void put(K key, V value) {
        int index = getBucketIndex(key);
        Node<K, V> current = buckets[index];

        // Check if key exists, update value
        while (current != null) {
            if (keysEqual(current.key, key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        // Insert at head of bucket
        Node<K, V> newNode = new Node<>(key, value);
        newNode.next = buckets[index];
        buckets[index] = newNode;
        size++;

        if ((float) size / buckets.length > LOAD_FACTOR) {
            resize();
        }
    }

    public V get(K key) {
        int index = getBucketIndex(key);
        Node<K, V> current = buckets[index];
        while (current != null) {
            if (keysEqual(current.key, key)) return current.value;
            current = current.next;
        }
        return null;
    }

    public V remove(K key) {
        int index = getBucketIndex(key);
        Node<K, V> current = buckets[index];
        Node<K, V> prev = null;

        while (current != null) {
            if (keysEqual(current.key, key)) {
                if (prev == null) buckets[index] = current.next;
                else prev.next = current.next;
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] oldBuckets = buckets;
        buckets = new Node[oldBuckets.length * 2];
        size = 0;

        for (Node<K, V> head : oldBuckets) {
            Node<K, V> current = head;
            while (current != null) {
                put(current.key, current.value);
                current = current.next;
            }
        }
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
                int len = 0;
                Node<K, V> n = bucket;
                while (n != null) {
                    len++;
                    n = n.next;
                }
                maxChain = Math.max(maxChain, len);
            }
        }
        System.out.println("Size: " + size + ", Buckets: " + buckets.length
                + ", Used: " + usedBuckets + ", Max chain: " + maxChain);
    }
}
