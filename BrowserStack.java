public class BrowserStack<E> implements Iterable<E>{
    private final BrowserLinkedList<E> list;

    public BrowserStack() {
        list = new BrowserLinkedList<>();
    }

    public java.util.Iterator<E> iterator() {
        return list.iterator();
    }

    public void push(E element) {
        list.add(element);
    }

    public E pop() {
        if (isEmpty()) {
            throw new java.util.EmptyStackException();
        }
        return list.remove(size() - 1);
    }
    
    public E peek() {
        if (isEmpty()) {
            throw new java.util.EmptyStackException();
        }
        return list.get(size() - 1);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }

    public void clear() {
        list.clear();
    }
}
