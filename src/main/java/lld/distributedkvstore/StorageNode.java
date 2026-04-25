package lld.distributedkvstore;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StorageNode<V> {
    private final String id;
    private final Map<String, VersionedValue<V>> data;
    private NodeStatus status;

    public StorageNode(String id) {
        this.id = id;
        this.data = new ConcurrentHashMap<>();
        this.status = NodeStatus.UP;
    }

    public String getId() {
        return id;
    }

    public NodeStatus getStatus() {
        return status;
    }

    public void markDown() {
        this.status = NodeStatus.DOWN;
    }

    public void markUp() {
        this.status = NodeStatus.UP;
    }

    public boolean isAvailable() {
        return status == NodeStatus.UP;
    }

    public void put(String key, VersionedValue<V> value) {
        ensureAvailable();
        data.put(key, value);
    }

    public VersionedValue<V> get(String key) {
        ensureAvailable();
        return data.get(key);
    }

    public void seed(String key, VersionedValue<V> value) {
        data.put(key, value);
    }

    public void printData() {
        System.out.println(id + " " + data);
    }

    private void ensureAvailable() {
        if (!isAvailable()) {
            throw new IllegalStateException("Node " + id + " is down");
        }
    }
}
