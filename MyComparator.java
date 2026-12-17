package campusnav;

// apna khud ka comparator interface - java.util.Comparator ka replacement
// isi ko MyPriorityQueue ke saath use karenge taake bataya ja sake ke
// do items mein se chota kaun hai
public interface MyComparator<T> {
    int compare(T a, T b);
}

