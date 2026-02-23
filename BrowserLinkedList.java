public class BrowserLinkedList<E> implements Iterable<E> {
    // Public methods
    public BrowserLinkedList() {
        clearLinkedList();
    }

    public java.util.Iterator<E> iterator() {
        return new LinkedListIterator();
    }

    public void clear() {
        clearLinkedList();
    }

    public int size() {
        return linkedListSize;
    }

    public boolean isEmpty() {
        return linkedListSize == 0;
    }

    public E get(int idx) {
        return getNode(idx).data;
    }

    public E set(int idx, E element) {
        Node<E> p = getNode(idx);
        E old = p.data;
        p.data = element;
        return old;
    }

    public boolean add(E element) {
        add(size(), element);
        return true;
    }

    public void add(int idx, E element) {
        addBefore(getNode(idx, 0, size()), element);
    }

    public E remove(int idx) {
        return remove(getNode(idx));
    }

    // Private methods, attributes, nested classes
    private int linkedListSize;
    private int modCount = 0;
    private Node<E> startNode;
    private Node<E> endNode;

    private void clearLinkedList() {
        startNode = new Node<E>(null, null, null);
        endNode = new Node<E>(null, startNode, null);
        startNode.next = endNode;
        linkedListSize = 0;
        modCount++;
    }

    private void addBefore(Node<E> p, E element) {
        Node<E> newNode = new Node<E>(element, p.prev, p);
        newNode.prev.next = newNode;
        p.prev = newNode;
        linkedListSize++;
        modCount++;
    }

    private E remove(Node<E> p) {
        p.next.prev = p.prev;
        p.prev.next = p.next;
        linkedListSize--;
        modCount++;
        return p.data;
    }

    private Node<E> getNode(int idx) {
        return getNode(idx, 0, size());
    }

    private Node<E> getNode(int idx, int lower, int upper) {
        Node<E> p;
        if (idx < lower || idx > upper) {
            throw new IndexOutOfBoundsException();
        }
        if (idx < size() / 2) {
            p = startNode.next;
            for (int i = 0; i < idx; i++)
                p = p.next;
        } else {
            p = endNode;
            for (int i = size(); i > idx; i--)
                p = p.prev;
        }
        return p;
    }

    private class LinkedListIterator implements java.util.Iterator<E> {
        private Node<E> curr = startNode.next;
        private int expectedModCount = modCount;
        private boolean canRemove = false;

        public boolean hasNext() {
            return curr != endNode;
        }

        public E next() {
            if (modCount != expectedModCount)
                throw new java.util.ConcurrentModificationException();
            if (!hasNext())
                throw new java.util.NoSuchElementException();
            E nextItem = curr.data;
            canRemove = true;
            return nextItem;
        }

        public void remove() {
            if (modCount != expectedModCount)
                throw new java.util.ConcurrentModificationException();
            if (!canRemove)
                throw new IllegalStateException(); 
            BrowserLinkedList.this.remove(curr.prev);
            expectedModCount++;
            canRemove = false;
        }
    }

    private static class Node<E> {
        public Node(E d, Node<E> p, Node<E> n) {
            data = d;
            prev = p;
            next = n;
        }

        public E data;
        public Node<E> prev;
        public Node<E> next;
    }
}
