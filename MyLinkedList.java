package campusnav;

import java.util.Iterator;
import java.util.NoSuchElementException;

// apni khud ki singly linked list - java.util.LinkedList ka replacement
// Note module ke liye Iterator/NoSuchElementException import kiya hai (data structure nahi hain,
// sirf loop aur error handling ke liye standard Java machinery hai)
public class MyLinkedList<T> implements Iterable<T> {

    private class Node {
        T data;
        Node next;
        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // list ke bilkul start mein add karta hai (path.addFirst(node) ke liye)
    public void addFirst(T value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    // list ke end mein add karta hai
    public void addLast(T value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // java.util.LinkedList ki tarah add() ka default behaviour addLast jaisa hai
    public void add(T value) {
        addLast(value);
    }

    // index se value nikalta hai (0-based, list.get(i) jaisa)
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // for-each loop ke liye (for (String s : path)) support karta hai
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
}
