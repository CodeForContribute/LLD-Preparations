package lld.designpatternsCopy.factoryCopy;

import lld.designpatternsCopy.IteratorCopy.Iterator;

public interface IterableCollection<T> {
    Iterator<T> createIterator();

    Iterator<T> createReverseIterator();
}
