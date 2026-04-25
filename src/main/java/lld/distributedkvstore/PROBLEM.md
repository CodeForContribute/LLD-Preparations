# Design a Distributed Key-Value Store

## Interviewer Prompt

> "Design a distributed key-value store like Dynamo/Cassandra at a high level. The system should support `put(key, value)`, `get(key)`, and `delete(key)`. Data must be partitioned across nodes, replicated for fault tolerance, and continue serving traffic when some nodes go down. How would you model the core classes and trade-offs?"

## Requirements to Clarify

1. **Scale**: How many keys and nodes are we targeting?
2. **Consistency**: Strong consistency or tunable consistency (ONE / QUORUM / ALL)?
3. **Replication**: How many replicas per key?
4. **Partitioning**: Mod-hash or consistent hashing?
5. **Failures**: What happens when a node is down during read/write?
6. **Conflict resolution**: Last-write-wins, vector clocks, custom merge?
7. **Persistence**: In-memory for LLD, or WAL + SSTables in production?

## Key Design Decisions

- How do we map keys to nodes with minimum rebalancing? (**Consistent Hashing**)
- How do we tolerate failures? (**Replication factor + tunable consistency**)
- How do we detect the latest value? (**Versioned records / timestamps**)
- How do we remove keys safely in a replicated system? (**Tombstones**)
- How do we heal stale replicas after recovery? (**Read repair**)

## Core Components

- **ConsistentHashRing**: Maps a key to a primary node and its replica set
- **StorageNode**: Owns local data and availability state
- **DistributedKeyValueStore**: Coordinates reads/writes across replicas
- **VersionedValue**: Stores value, version, timestamp, and delete marker
- **ConsistencyLevel**: Encodes `ONE`, `QUORUM`, and `ALL`

## Patterns to Consider

- **Strategy** - different partitioning / conflict-resolution policies
- **Observer** - cluster membership and node-health change notifications
- **Decorator** - add metrics, logging, retries around node operations

## Difficulty: Hard | Companies: Amazon, Meta, Google, Uber, Apple

---
*This is a classic bridge question between LLD and system design. Focus on clean object modeling first, then discuss real-world concerns like hinted handoff, compaction, anti-entropy, and rebalancing.*
