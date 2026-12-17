package campusnav;

import java.util.Iterator;
import java.util.NoSuchElementException;

// apni khud ki dynamic array list - java.util.ArrayList ka replacement
// jab array bhar jaye to size double karke resize kar deta hai (jaisa ArrayList andar karta hai)
@SuppressWarnings("unchecked")
public class MyArrayList<T> implements Iterable<T> {

    private Object[] data;
    private int size;

    public MyArrayList() {
        data = new Object[10]; // starting capacity
        size = 0;
    }

    public void add(T value) {
        if (size == data.length) {
            resize();
        }
        data[size] = value;
        size++;
    }

    private void resize() {
        Object[] newData = new Object[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (T) data[index];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < size;
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                return (T) data[index++];
            }
        };
    }
}

