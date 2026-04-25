package lld.distributedkvstore;

import java.util.List;

/**
 * DISTRIBUTED KEY-VALUE STORE - Asked by: Amazon, Meta, Google, Uber
 *
 * APPROACH:
 * 1. Consistent hashing decides the primary node for each key
 * 2. Replication factor places copies on the next N-1 distinct nodes
 * 3. Consistency level (ONE / QUORUM / ALL) controls read-write guarantees
 * 4. Versioned values resolve conflicts using last-write-wins
 * 5. Reads trigger read-repair when a replica is stale
 *
 * KEY DESIGN DECISIONS:
 * - Virtual nodes reduce hot spots in the hash ring
 * - Tombstones model deletes safely in a replicated system
 * - Node availability is explicit so failure scenarios are easy to demo
 * - Quorum is the sweet spot for balancing availability vs consistency
 *
 * REAL SYSTEM EXTENSIONS:
 * - Hinted handoff for writes to down nodes
 * - Background anti-entropy / Merkle trees
 * - Vector clocks instead of pure last-write-wins
 * - Persistent SSTables + WAL instead of in-memory maps
 */
public class Demo {
    public static void main(String[] args) {
        StorageNode<String> nodeA = new StorageNode<>("node-A");
        StorageNode<String> nodeB = new StorageNode<>("node-B");
        StorageNode<String> nodeC = new StorageNode<>("node-C");
        StorageNode<String> nodeD = new StorageNode<>("node-D");

        DistributedKeyValueStore<String> store =
                new DistributedKeyValueStore<>(List.of(nodeA, nodeB, nodeC, nodeD), 3, 20);

        System.out.println("Put user:1 with QUORUM = "
                + store.put("user:1", "Alice", ConsistencyLevel.QUORUM));
        System.out.println("Get user:1 with ONE = "
                + store.get("user:1", ConsistencyLevel.ONE).orElse("<missing>"));

        nodeB.markDown();
        System.out.println("\nnode-B is DOWN");
        System.out.println("Put user:1 update with ALL = "
                + store.put("user:1", "Alice-v2", ConsistencyLevel.ALL));
        System.out.println("Put user:1 update with QUORUM = "
                + store.put("user:1", "Alice-v2", ConsistencyLevel.QUORUM));

        nodeB.markUp();
        nodeB.seed("user:1", new VersionedValue<>("Alice", 1, System.currentTimeMillis() - 1000, false));
        System.out.println("\nnode-B recovered with stale data");
        System.out.println("Get user:1 with QUORUM = "
                + store.get("user:1", ConsistencyLevel.QUORUM).orElse("<missing>"));

        System.out.println("Delete user:1 with QUORUM = "
                + store.delete("user:1", ConsistencyLevel.QUORUM));
        System.out.println("Get user:1 after delete = "
                + store.get("user:1", ConsistencyLevel.ONE).orElse("<missing>"));

        store.printClusterState();
    }
}
