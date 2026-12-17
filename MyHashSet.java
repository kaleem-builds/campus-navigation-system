package campusnav;

// apna khud ka hash set - java.util.HashSet ka replacement
// andar se MyHashMap<T, Boolean> use kar raha hai (jaisa HashSet asal mein
// andar se HashMap use karta hai)
public class MyHashSet<T> {

    private MyHashMap<T, Boolean> map;

    public MyHashSet() {
        map = new MyHashMap<>();
    }

    public void add(T value) {
        map.put(value, true);
    }

    public boolean contains(T value) {
        return map.containsKey(value);
    }

    public int size() {
        return map.size();
    }
}
