package lld.distributedkvstore;

public enum ConsistencyLevel {
    ONE {
        @Override
        public int requiredAcks(int replicaCount) {
            return 1;
        }
    },
    QUORUM {
        @Override
        public int requiredAcks(int replicaCount) {
            return (replicaCount / 2) + 1;
        }
    },
    ALL {
        @Override
        public int requiredAcks(int replicaCount) {
            return replicaCount;
        }
    };

    public abstract int requiredAcks(int replicaCount);
}
