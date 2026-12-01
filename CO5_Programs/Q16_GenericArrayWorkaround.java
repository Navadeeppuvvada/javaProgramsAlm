import java.util.ArrayList;

class MyStorage<T> {
    private ArrayList<T> items = new ArrayList<>();

    void add(T item) {
        items.add(item);
    }

    T get(int index) {
        return items.get(index);
    }

    int size() {
        return items.size();
    }
}

public class Q16_GenericArrayWorkaround {
    public static void main(String[] args) {
        MyStorage<String> s = new MyStorage<>();
        s.add("Java");
        s.add("Generics");
        s.add("TypeErasure");

        for (int i = 0; i < s.size(); i++) {
            System.out.println(s.get(i));
        }
    }
}
