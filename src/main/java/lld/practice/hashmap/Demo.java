package lld.practice.hashmap;

/**
 * DESIGN HASHMAP - Asked by: Google, Amazon, Meta, Microsoft
 * <p>
 * APPROACH:
 * 1. Array of buckets (linked list heads) - default capacity 16
 * 2. Hash function: key.hashCode() % buckets.length
 * 3. Collision handling: chaining (linked list per bucket)
 * 4. Dynamic resizing: when load factor > 0.75, double capacity and rehash
 * <p>
 * KEY DESIGN DECISIONS:
 * - Chaining over open addressing: simpler, handles high load gracefully
 * - Load factor 0.75: balance between space and time (same as Java's HashMap)
 * - Resize doubles capacity and rehashes all entries
 * - Null key supported (mapped to bucket 0)
 * - Insert at head of chain: O(1) insertion
 * <p>
 * TIME COMPLEXITY:
 * - Average: O(1) for get/put/remove
 * - Worst case: O(n) if all keys hash to same bucket
 * - Amortized O(1) including resize cost
 * <p>
 * SPACE: O(n) where n = number of entries
 * <p>
 * INTERVIEW TIP: Discuss hash function quality, collision strategies
 * (chaining vs open addressing), and when to use TreeMap vs HashMap
 */
public class Demo {
    public static void main(String[] args) {
        HashMapImpl<String, Integer> map = new HashMapImpl<>();

        map.put("Alice", 90);
        map.put("Bob", 85);
        map.put("Charlie", 92);
        map.put("Diana", 88);

        System.out.println("Get Alice: " + map.get("Alice"));
        System.out.println("Get Bob: " + map.get("Bob"));
        System.out.println("Contains Diana: " + map.containsKey("Diana"));
        System.out.println("Size: " + map.size());

        map.put("Alice", 95); // Update
        System.out.println("Updated Alice: " + map.get("Alice"));

        map.remove("Bob");
        System.out.println("After removing Bob: " + map.get("Bob"));
        System.out.println("Size: " + map.size());

        // Add many entries to trigger resize
        System.out.println("\n--- Adding 50 entries to trigger resize ---");
        for (int i = 0; i < 50; i++) map.put("Key" + i, i);
        map.printStats();
    }
}

