package lld.designpatternsCopy.IteratorCopy;

/*
* ITERATOR PATTERN
* ================
*
* Intent: Provide a way to access elements of a collection SEQUENTIALLY
            without exposing its underlying representations
            *
     The Key insight: u can iterate over a LinkedList, Tree, Graph, HashMap
     * all with the same hasNext()/next() interface. The client doesn't know or care about the internal ds
     *
     * Real-world example:
     *  - java.util.Iterator ( the Definitive example)
     *  - java enhanced for-loop ( uses Iterable/Iterator under the hood)
     *  - JDBC ResultSet ( next() to iterate rows)
     *  - Stream API ( lazily iterates elements)
     *  - Database cursors
     *
     *
 */

public interface Iterator <T> {
    boolean hasNext();
    T next();
    void reset();
}
