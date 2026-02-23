import java.util.*;

public class StackIterator<E> implements Iterator<E> {

    private final Iterator<E> iterator;

    public StackIterator(BrowserStack<E> stack) {
        iterator = stack.iterator();
    }

    public boolean hasNext() {
        return iterator.hasNext();
    }

    public E next() {
        return iterator.next();
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }
}