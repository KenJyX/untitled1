package minHeap;

import java.util.*;

@SuppressWarnings("unchecked")
public class MinHeap<T extends Comparable<? super T>> implements MinHeapInterface<T> {

    private T[] heap;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    public MinHeap() {
        this.heap = (T[]) new Comparable[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public MinHeap(Collection<? extends T> items) {
        int cap = Math.max(DEFAULT_CAPACITY, items.size() + 2);
        this.heap = (T[]) new Comparable[cap];
        int i = 1;
        for (T x : items) heap[i++] = x;
        this.size = items.size();
        for (int root = size / 2; root >= 1; root--) reheapDown(root);
    }

    @Override
    public void add(T newEntry) {
        ensureCapacity();
        heap[++size] = newEntry;
        reheapUp(size);
    }

    @Override
    public T removeMin() {
        if (isEmpty()) return null;
        T root = heap[1];
        heap[1] = heap[size];
        heap[size] = null;
        size--;
        if (!isEmpty()) reheapDown(1);
        return root;
    }

    @Override
    public T getMin() { return isEmpty() ? null : heap[1]; }

    @Override
    public int getSize() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public void clear() { Arrays.fill(heap, null); size = 0; }

    private void reheapUp(int idx) {
        int cur = idx;
        while (cur > 1) {
            int parent = cur / 2;
            if (heap[cur].compareTo(heap[parent]) < 0) {
                swap(cur, parent);
                cur = parent;
            } else break;
        }
    }

    private void reheapDown(int idx) {
        int cur = idx;
        while (2 * cur <= size) {
            int left = 2 * cur, right = left + 1, smaller = left;
            if (right <= size && heap[right].compareTo(heap[left]) < 0) smaller = right;
            if (heap[smaller].compareTo(heap[cur]) < 0) {
                swap(cur, smaller);
                cur = smaller;
            } else break;
        }
    }

    private void swap(int i, int j) { T t = heap[i]; heap[i] = heap[j]; heap[j] = t; }

    private void ensureCapacity() {
        if (size + 1 >= heap.length) heap = Arrays.copyOf(heap, heap.length * 2);
    }
}