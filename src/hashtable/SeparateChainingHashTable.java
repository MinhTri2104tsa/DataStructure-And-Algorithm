package src.hashtable;

import org.jetbrains.annotations.NotNull;
import src.collection.DefaultDoublyLinkedList;
import src.collection.DoublyLinkedList;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

public class SeparateChainingHashTable<K,V> implements HashTableADT<K,V>{
    private static final int DEFAULT_CAPACITY = 10;
    private static final double DEFAULT_LOAD_FACTOR = 0.5;

    private final double loadFactor;
    private DoublyLinkedList<Node<K,V>>[] table;
    private int size =0, capacity, threshold;

    public SeparateChainingHashTable() {
        this(DEFAULT_LOAD_FACTOR, DEFAULT_CAPACITY);
    }

    public SeparateChainingHashTable(int capacity) {
        this(DEFAULT_LOAD_FACTOR, capacity);
    }

    public SeparateChainingHashTable(double loadFactor, int capacity) {
        if(capacity < 0) throw new IllegalArgumentException("capacity < 0");
        if(loadFactor <= 0 || Double.isNaN(loadFactor) || Double.isInfinite(loadFactor)){
            throw new IllegalArgumentException("loadFactor <= 0 || Double.isNaN(loadFactor)");
        }
        this.loadFactor = loadFactor;
        this.capacity = Math.max(DEFAULT_CAPACITY, capacity);
        this.threshold = (int) (this.capacity * loadFactor);
        table = new DoublyLinkedList[this.capacity];
    }


    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public int hashCodeToIndex(int hashedKey) {
        return (int) ((hashedKey & 0xFFFFFFFFFL) % capacity);
    }

    @Override
    public void clear() {
        Arrays.fill(table, null);
        size = 0;
    }

    @Override
    public boolean has(Object key) {
        int index = hashCodeToIndex(key.hashCode());
        DoublyLinkedList<Node<K,V>> linkedList = table[index];
        if(linkedList == null || linkedList.isEmpty()) return false;
        Iterator<Node<K,V>> iterator = linkedList.iterator();
        while(iterator.hasNext()){
            Node<K,V> node = iterator.next();
            if(node.getKey().equals(key)) return true;
        }
        return false;
    }

    @Override
    public V insert(K key, V value) {
        int index = hashCodeToIndex(key.hashCode());
        DoublyLinkedList<Node<K,V>> linkedList = table[index];


        if(linkedList == null) table[index] = linkedList = new DefaultDoublyLinkedList<>();

        Node<K,V> existedNode = null;
        Iterator<Node<K,V>> iterator = linkedList.iterator();

        while(iterator.hasNext()){
            Node<K,V> node = iterator.next();
            if(node.getKey().equals(key)) existedNode = node;
        }
        if(existedNode == null){
            linkedList.add(new Node<>(key,value));
            if(++size > threshold){
                resizeTable();
            }
            return null;
        }else {
            V oldValue = existedNode.getValue();
            existedNode.setValue(value);
        return oldValue;
        }
    }

    private void resizeTable() {
        capacity *=2;
        threshold = (int) (capacity * loadFactor);

        DoublyLinkedList<Node<K,V>>[] newTable = new DefaultDoublyLinkedList[capacity];
        for (int i = 0; i < table.length; i++) {
            if(table[i] == null) continue;
            Iterator<Node<K,V>> iterator = table[i].iterator();

            while(iterator.hasNext()){
                Node<K,V> node = iterator.next();
                int index = hashCodeToIndex(node.getHash ());
                DoublyLinkedList<Node<K,V>> linkedList = newTable[index];
                if(linkedList == null) newTable[index] = linkedList = new DefaultDoublyLinkedList<>();
                linkedList.add(node);
            }
            table[i].clear();
            table[i] = null;
        }
        table = newTable;
    }

    @Override
    public V get(Object key) {
        int index = hashCodeToIndex(key.hashCode());
        DoublyLinkedList<Node<K,V>> linkedList = table[index];


        if(linkedList == null || linkedList.isEmpty()) return null;
        Iterator<Node<K,V>> iterator = linkedList.iterator();

        while(iterator.hasNext()){
            Node<K,V> node = iterator.next();
            if(node.getKey().equals(key)) return node.getValue();
        }
        return null;
    }

    @Override
    public V remove(K key) {
        int index = hashCodeToIndex(key.hashCode());
        DoublyLinkedList<Node<K,V>> linkedList = table[index];

        if(linkedList == null || linkedList.isEmpty()) return null;
        Iterator<Node<K,V>> iterator = linkedList.iterator();

        while(iterator.hasNext()){
            Node<K,V> node = iterator.next();
            if(node.getKey().equals(key)) linkedList.remove(node);
            --size;
            return node.getValue();
        }
        return null;
    }

    @NotNull
    @Override
    public Iterator iterator() {
        final int elementCount = size();
        return new Iterator() {
            int index = 0;
            Iterator<Node<K,V>> bucketIterator = table[0] == null ? null : table[0].iterator();
            @Override
            public boolean hasNext() {
                if(elementCount != size()) throw new ConcurrentModificationException("Table is full");

                if(bucketIterator == null || !bucketIterator.hasNext()) {
                    while (++index < capacity) {
                        if(table[index] != null || !table[index].isEmpty()){
                            bucketIterator = table[index].iterator();
                            break;
                        }
                    }
                }
                return index < capacity;
            }

            @Override
            public Object next() {
                return bucketIterator.next().getKey();
            }
        };
    }
}
