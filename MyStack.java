package campusnav;

// apna khud ka stack - java.util.Stack ka replacement
// andar se MyArrayList use kar raha hai, bas push/get/size expose karta hai
public class MyStack<T> {

    private MyArrayList<T> data;

    public MyStack() {
        data = new MyArrayList<>();
    }

    // stack ke top pe naya item daalta hai
    public void push(T value) {
        data.add(value);
    }

    // index se value nikalta hai (0 = sabse purana / bottom, size-1 = sabse naya / top)
    public T get(int index) {
        return data.get(index);
    }

    public int size() {
        return data.size();
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }
}
