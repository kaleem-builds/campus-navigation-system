package campusnav;

// apni khud ki min-heap based priority queue - java.util.PriorityQueue ka replacement
// array-based binary heap hai: har node ke children index (2i+1) aur (2i+2) par hote hain,
// aur parent index (i-1)/2 par hota hai
@SuppressWarnings("unchecked")
public class MyPriorityQueue<T> {

    private Object[] heap;
    private int size;
    private MyComparator<T> comparator;

    // constructor mein comparator lena zaroori hai taake pata chale
    // kaunsa item "chota" hai (Dijkstra ke case mein: dist map ki value)
    public MyPriorityQueue(MyComparator<T> comparator) {
        this.comparator = comparator;
        heap = new Object[16];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // naya item add karke usko upar sift kar deta hai jab tak heap property theek na ho
    public void add(T value) {
        if (size == heap.length) {
            resize();
        }
        heap[size] = value;
        siftUp(size);
        size++;
    }

    // sabse chota item (root) nikal ke wapis karta hai
    public T poll() {
        if (isEmpty()) return null;
        T top = (T) heap[0];
        size--;
        heap[0] = heap[size];
        heap[size] = null;
        siftDown(0);
        return top;
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (comparator.compare((T) heap[index], (T) heap[parent]) < 0) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && comparator.compare((T) heap[left], (T) heap[smallest]) < 0) {
                smallest = left;
            }
            if (right < size && comparator.compare((T) heap[right], (T) heap[smallest]) < 0) {
                smallest = right;
            }
            if (smallest == index) break;

            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {
        Object temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    private void resize() {
        Object[] newHeap = new Object[heap.length * 2];
        for (int i = 0; i < heap.length; i++) {
            newHeap[i] = heap[i];
        }
        heap = newHeap;
    }
}
