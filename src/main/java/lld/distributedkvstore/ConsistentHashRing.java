package lld.distributedkvstore;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;

public class ConsistentHashRing<V> {
    private final TreeMap<Integer, StorageNode<V>> ring;
    private final int virtualNodes;

    public ConsistentHashRing(Collection<StorageNode<V>> nodes, int virtualNodes) {
        this.ring = new TreeMap<>();
        this.virtualNodes = virtualNodes;
        for (StorageNode<V> node : nodes) {
            addNode(node);
        }
    }

    public void addNode(StorageNode<V> node) {
        for (int i = 0; i < virtualNodes; i++) {
            ring.put(hash(node.getId() + "#" + i), node);
        }
    }

    public List<StorageNode<V>> getReplicas(String key, int replicaCount) {
        if (ring.isEmpty()) {
            return List.of();
        }

        Set<StorageNode<V>> replicas = new LinkedHashSet<>();
        int keyHash = hash(key);

        collectNodes(ring.tailMap(keyHash, true), replicas, replicaCount);
        if (replicas.size() < replicaCount) {
            collectNodes(ring, replicas, replicaCount);
        }
        return new ArrayList<>(replicas);
    }

    private void collectNodes(NavigableMap<Integer, StorageNode<V>> source,
                              Set<StorageNode<V>> replicas,
                              int replicaCount) {
        for (StorageNode<V> node : source.values()) {
            replicas.add(node);
            if (replicas.size() == replicaCount) {
                return;
            }
        }
    }

    private int hash(String value) {
        return Math.floorMod(value.hashCode(), Integer.MAX_VALUE);
    }
}
