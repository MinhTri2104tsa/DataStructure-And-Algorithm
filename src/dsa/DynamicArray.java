package src.dsa;

import java.util.Iterator;

// Static array -> Lưu trữ , truy xuất chuỗi dữ liệu
/*
    Địa chỉ
 * IO buffer
 * Search table
 * Return type
 */
//Độ phức tạp
/*
 **** Dynamic Array
 * Access O(1)
 * Search O(n)
 * Insert O(n)
 * Append O(1)
 * Delete O(n)
 *
 ****** Static Array
 * Access O(1)
 * Search O(n)
 * Insert N/A -> not
 * Append N/A -> not
 * Delete N/A -> not , fixed size
 *
 */
class DynamicArray<T> implements Iterable<T> {

    private T[] arr;
    private int capacity = 0;
    private int size = 0;


    public DynamicArray() {
        this(10);
    }

    public DynamicArray(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("Capacity cannot be negative: " + capacity);
        this.capacity = capacity;
        arr = (T[]) new Object[capacity];
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public T get(int index) {
        return arr[index];
    }

    public void set(int index, T element) {
        arr[index] = element;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            arr[i] = null;
        }
        size = 0;
    }

    public void add(T element) {
        if (size >= capacity - 1) {
            if (capacity == 0) capacity = 1;
            else {
                capacity *= 2;
            }
            T[] newArr = (T[]) new Object[capacity];
            for (int i = 0; i < arr.length; i++) {
                newArr[i] = arr[i];
            }
            arr = newArr;
        }
        arr[size++] = element;
    }

    private void removeAt(int removeIndex) {
        if (removeIndex >= size || removeIndex <= 0) throw new IndexOutOfBoundsException();

        T[] newArr = (T[]) new Object[capacity];

        for (int oldArrIndex = 0, newArrIndex = 0; oldArrIndex < size; oldArrIndex++, newArrIndex++) {
            if (oldArrIndex == removeIndex) newArrIndex--;
            else newArr[newArrIndex] = arr[oldArrIndex];
        }
        arr = newArr;
        capacity = --size;
    }


    public void remove(Object object) {
        int removeIndex = indexOf(object);
        removeAt(removeIndex);
    }

    private int indexOf(Object object) {
        for (int i = 0; i < size; i++) {
            if (object == null)
                if (arr[i] == null) return i;
                else {
                    if (object.equals(arr[i])) {
                        return i;
                    }
                }
        }
        return -1;
    }

    public boolean contain(Object object) {
        return indexOf(object) != -1;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            int index = 0;

            @Override
            public boolean hasNext() {
                return index < size();
            }

            @Override
            public T next() {
                return arr[index++];
            }
        };
    }

    @Override
    public String toString() {
        if (size == 0) return "[]";
        else {
            StringBuilder sb = new StringBuilder(size);
            sb.append("[");
            for (int i = 0; i < size - 1; i++) {
                sb.append(arr[i]).append(",");
            }
            sb.append(arr[size - 1]).append("]");
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        DynamicArray<String> dynamicArray = new DynamicArray<>();
        dynamicArray.add("O");
        dynamicArray.add("O");
        dynamicArray.add("O");
        dynamicArray.add("O");
        dynamicArray.add("O");
        System.out.println(dynamicArray.toString());
    }

    public T removeAtWithoutMoving(int i) {
        if(i >= size || i < 0) throw new IndexOutOfBoundsException();
        T item = arr[i];
        arr[i] = null;
        capacity = --size;
        return item;
    }

}
