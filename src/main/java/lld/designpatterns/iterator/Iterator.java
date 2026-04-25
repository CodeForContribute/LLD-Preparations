package lld.designpatterns.iterator;

/*
 * ITERATOR PATTERN
 * ================
 * Intent: Provide a way to access elements of a collection SEQUENTIALLY
 *         without exposing its underlying representation.
 *
 * The key insight: you can iterate over a LinkedList, Tree, Graph, HashMap
 * all with the same hasNext()/next() interface. The client doesn't know
 * or care about the internal data structure!
 *
 * Real-world examples:
 *   - java.util.Iterator (the DEFINITIVE example)
 *   - Java enhanced for-loop (uses Iterable/Iterator under the hood)
 *   - JDBC ResultSet (next() to iterate rows)
 *   - Stream API (lazily iterates elements)
 *   - Database cursors
 */
public interface Iterator<T> {
    boolean hasNext();
    T next();
    void reset();
}
