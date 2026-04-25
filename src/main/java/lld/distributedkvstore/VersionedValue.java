package lld.distributedkvstore;

public class VersionedValue<V> {
    private final V value;
    private final long version;
    private final long timestamp;
    private final boolean deleted;

    public VersionedValue(V value, long version, long timestamp, boolean deleted) {
        this.value = value;
        this.version = version;
        this.timestamp = timestamp;
        this.deleted = deleted;
    }

    public V getValue() {
        return value;
    }

    public long getVersion() {
        return version;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public boolean isNewerThan(VersionedValue<V> other) {
        if (other == null) return true;
        if (version != other.version) return version > other.version;
        return timestamp >= other.timestamp;
    }

    @Override
    public String toString() {
        if (deleted) {
            return "VersionedValue{TOMBSTONE v=" + version + "}";
        }
        return "VersionedValue{value=" + value + ", version=" + version + "}";
    }
}
