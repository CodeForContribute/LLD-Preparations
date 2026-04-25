package lld.designpatterns.iterator;

public interface IterableCollection<T> {
    Iterator<T> createIterator();

    Iterator<T> createReverseIterator();
}
