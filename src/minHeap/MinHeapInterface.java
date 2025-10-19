package minHeap;

public interface MinHeapInterface<T extends Comparable<? super T>> {
    void add(T newEntry);
    T removeMin();
    T getMin();
    int getSize();
    boolean isEmpty();
    void clear();
}