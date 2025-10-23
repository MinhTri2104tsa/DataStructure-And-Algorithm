
package src.collection;


public interface DoublyLinkedList<T> extends Iterable<T> {

    void clear();

    int size();

    boolean isEmpty();

    void add(T element);

    void addFirst(T element);

    void addLast(T element);

    T peekFirst();

    T peekLast();

    T removeFirst();

    T removeLast();

    T remove(Node<T> element);

    boolean remove(Object element);

    T removeAt(int index);

    int indexOf(Object element);

    boolean contains(Object element);


}
