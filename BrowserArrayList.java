public class BrowserArrayList<E> implements Iterable<E> {
    // Public methods
    public BrowserArrayList() {
        clearArrayList();
    }

    public java.util.Iterator<E> iterator() {
        return new ArrayListIterator();
    }

    public void clear() {
        clearArrayList();
    }

    public int size() {
        return arrayListSize;
    }

    public boolean isEmpty() {
        return arrayListSize == 0;
    }

    public E get(int idx) {
        if (idx < 0 || idx >= size())
            throw new ArrayIndexOutOfBoundsException();
        return arrayListItems[idx];
    }

    public E set(int idx, E value) {
        if (idx < 0 || idx >= size())
            throw new ArrayIndexOutOfBoundsException();
        E old = arrayListItems[idx];
        arrayListItems[idx] = value;
        return old;
    }

    public boolean add(E element) {
        add(size(), element);
        return true;
    }

    public void add(int idx, E element) {
        if (arrayListItems.length == size())
            ensureCapacity(size() * 2 + 1);
        for (int i = size(); i > idx; i--)
            arrayListItems[i] = arrayListItems[i - 1];
        arrayListItems[idx] = element;
        arrayListSize++;
    }

    public E remove(int idx) {
        E removed = arrayListItems[idx];
        for (int i = idx; i < size() - 1; i++)
            arrayListItems[i] = arrayListItems[i + 1];
        arrayListSize--;
        return removed;
    }

    public void ensureCapacity(int newCapacity) {
        if (newCapacity > DEFAULT_MAX_SIZE) {
            return;
        }
        E[] oldItems = arrayListItems;
        arrayListItems = (E[]) new Object[newCapacity];
        for (int i = 0; i < size(); i++)
            arrayListItems[i] = oldItems[i];
    }

    // Private methods, attributes, nested classes
    private static final int DEFAULT_MAX_SIZE = 20;
    private int arrayListSize;
    private E[] arrayListItems;

    private void clearArrayList() {
        arrayListSize = 0;
        ensureCapacity(DEFAULT_MAX_SIZE);
    }

    private class ArrayListIterator implements java.util.Iterator<E> {
        public boolean hasNext() {
            return curr < size();
        }

        public E next() {
            if (!hasNext())
                throw new java.util.NoSuchElementException();
            return arrayListItems[curr++];
        }

        public void remove() {
            BrowserArrayList.this.remove(--curr);
        }

        private int curr = 0;
    }
}