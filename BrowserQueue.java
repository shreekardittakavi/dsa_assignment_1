import java.util.NoSuchElementException;

public class BrowserQueue<E> implements Iterable<E>{
    private final BrowserArrayList<E> list;
    private int front = 0;
    private int count = 0;

    public BrowserQueue() {
        list = new BrowserArrayList<>();
    }

    public java.util.Iterator<E> iterator() {
        return new java.util.Iterator<E>() {
            private int seen = 0;
            
            public boolean hasNext() {
                return seen < count;
            }

            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                E val = list.get((front + seen) % list.size());
                seen++;
                return val;
            }
        };
    }

    public void enqueue(E element) {
        if (count == list.size()) {
            list.add(null);
        }
        int rearIndex = (front + count) % list.size();
        list.set(rearIndex, element);
        count++;
    }

    public E dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        E value = list.get(front);
        list.set(front, null);
        front = (front + 1) % list.size();
        count--;
        return value;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }

    public void clear() {
        list.clear();
        front = 0;
        count = 0;
    }
}
