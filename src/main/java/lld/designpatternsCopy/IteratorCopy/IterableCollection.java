package lld.designpatternsCopy.IteratorCopy;

public interface IterableCollection<T> {
    Iterator<T> createIterator();

    Iterator<T> createReverseIterator();
}
