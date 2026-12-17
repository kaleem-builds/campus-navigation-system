package campusnav;

public class MyHashMap<K, V> {

    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Object[] buckets;
    private int capacity;
    private int size;

    public MyHashMap() {
        capacity = 16;
        buckets = new Object[capacity];
        size = 0;
    }

    // key ke hashcode se pata karta hai wo konse bucket mein jayegi
    private int getBucketIndex(K key) {
        int hash = key.hashCode();
        return Math.abs(hash) % capacity;
    }

    @SuppressWarnings("unchecked")
    public void put(K key, V value) {
        // load factor 0.75 se zyada ho gaya to bucket array double kar do
        if ((double) size / capacity >= 0.75) {
            resize();
        }

        int index = getBucketIndex(key);
        Entry<K, V> current = (Entry<K, V>) buckets[index];

        // agar key already maujood hai to sirf value update kar do
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        // naya entry bucket ke start mein daal do
        Entry<K, V> newEntry = new Entry<>(key, value);
        newEntry.next = (Entry<K, V>) buckets[index];
        buckets[index] = newEntry;
        size++;
    }

    @SuppressWarnings("unchecked")
    public V get(K key) {
        int index = getBucketIndex(key);
        Entry<K, V> current = (Entry<K, V>) buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    // agar key nahi milti to defaultValue return karta hai (HashMap.getOrDefault jaisa)
    public V getOrDefault(K key, V defaultValue) {
        V value = get(key);
        return (value != null) ? value : defaultValue;
    }

    @SuppressWarnings("unchecked")
    public boolean containsKey(K key) {
        int index = getBucketIndex(key);
        Entry<K, V> current = (Entry<K, V>) buckets[index];
        while (current != null) {
            if (current.key.equals(key)) return true;
            current = current.next;
        }
        return false;
    }

    // bucket array double karke sab entries dobara daalta hai (rehash)
    @SuppressWarnings("unchecked")
    private void resize() {
        Object[] oldBuckets = buckets;
        capacity *= 2;
        buckets = new Object[capacity];
        size = 0;

        for (Object headObj : oldBuckets) {
            Entry<K, V> current = (Entry<K, V>) headObj;
            while (current != null) {
                put(current.key, current.value);
                current = current.next;
            }
        }
    }

    public int size() {
        return size;
    }

    // saari keys ek MyArrayList mein wapis karta hai (HashMap.keySet() ka replacement)
    @SuppressWarnings("unchecked")
    public MyArrayList<K> keys() {
        MyArrayList<K> result = new MyArrayList<>();
        for (Object headObj : buckets) {
            Entry<K, V> current = (Entry<K, V>) headObj;
            while (current != null) {
                result.add(current.key);
                current = current.next;
            }
        }
        return result;
    }
}