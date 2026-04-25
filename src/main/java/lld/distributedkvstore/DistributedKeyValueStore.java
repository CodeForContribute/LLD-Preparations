package lld.distributedkvstore;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DistributedKeyValueStore<V> {
    private final List<StorageNode<V>> nodes;
    private final ConsistentHashRing<V> hashRing;
    private final int replicationFactor;
    private final Map<String, Long> versionTracker;

    public DistributedKeyValueStore(List<StorageNode<V>> nodes, int replicationFactor, int virtualNodes) {
        this.nodes = new ArrayList<>(nodes);
        this.hashRing = new ConsistentHashRing<>(nodes, virtualNodes);
        this.replicationFactor = Math.min(replicationFactor, nodes.size());
        this.versionTracker = new LinkedHashMap<>();
    }

    public boolean put(String key, V value, ConsistencyLevel consistencyLevel) {
        long version = nextVersion(key);
        VersionedValue<V> record = new VersionedValue<>(value, version, System.currentTimeMillis(), false);
        return replicateWrite(key, record, consistencyLevel);
    }

    public boolean delete(String key, ConsistencyLevel consistencyLevel) {
        long version = nextVersion(key);
        VersionedValue<V> tombstone = new VersionedValue<>(null, version, System.currentTimeMillis(), true);
        return replicateWrite(key, tombstone, consistencyLevel);
    }

    public Optional<V> get(String key, ConsistencyLevel consistencyLevel) {
        List<StorageNode<V>> replicas = hashRing.getReplicas(key, replicationFactor);
        int requiredReads = consistencyLevel.requiredAcks(replicas.size());

        int successfulReads = 0;
        VersionedValue<V> latest = null;
        Map<StorageNode<V>, VersionedValue<V>> responses = new LinkedHashMap<>();

        for (StorageNode<V> node : replicas) {
            if (!node.isAvailable()) {
                continue;
            }
            VersionedValue<V> record = node.get(key);
            successfulReads++;
            responses.put(node, record);
            if (record != null && record.isNewerThan(latest)) {
                latest = record;
            }
        }

        if (successfulReads < requiredReads) {
            return Optional.empty();
        }

        if (latest != null) {
            repairStaleReplicas(key, latest, responses);
        }

        if (latest == null || latest.isDeleted()) {
            return Optional.empty();
        }
        return Optional.of(latest.getValue());
    }

    public void printClusterState() {
        System.out.println("\n--- Cluster State ---");
        for (StorageNode<V> node : nodes) {
            System.out.print(node.getId() + " [" + node.getStatus() + "] -> ");
            node.printData();
        }
    }

    private boolean replicateWrite(String key, VersionedValue<V> record, ConsistencyLevel consistencyLevel) {
        List<StorageNode<V>> replicas = hashRing.getReplicas(key, replicationFactor);
        int requiredWrites = consistencyLevel.requiredAcks(replicas.size());
        int successfulWrites = 0;

        for (StorageNode<V> node : replicas) {
            if (!node.isAvailable()) {
                continue;
            }
            node.put(key, record);
            successfulWrites++;
        }
        return successfulWrites >= requiredWrites;
    }

    private void repairStaleReplicas(String key,
                                     VersionedValue<V> latest,
                                     Map<StorageNode<V>, VersionedValue<V>> responses) {
        for (Map.Entry<StorageNode<V>, VersionedValue<V>> entry : responses.entrySet()) {
            StorageNode<V> node = entry.getKey();
            VersionedValue<V> current = entry.getValue();
            if (latest.isNewerThan(current)) {
                node.put(key, latest);
            }
        }
    }

    private long nextVersion(String key) {
        long version = versionTracker.getOrDefault(key, 0L) + 1;
        versionTracker.put(key, version);
        return version;
    }
}
