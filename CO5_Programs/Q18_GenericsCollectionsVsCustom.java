import java.util.ArrayList;
import java.util.List;

class OldList {
    private Object[] data = new Object[10];
    private int size = 0;

    void add(Object o) {
        data[size++] = o;
    }

    Object get(int i) {
        return data[i];
    }
}

class MyList<T> {
    private ArrayList<T> data = new ArrayList<>();

    void add(T item) {
        data.add(item);
    }

    T get(int i) {
        return data.get(i);
    }
}

public class Q18_GenericsCollectionsVsCustom {
    public static void main(String[] args) {
        List<String> a = new ArrayList<>();
        a.add("Ravi");
        String s1 = a.get(0);
        System.out.println("Built-in generic collection: " + s1);

        MyList<String> b = new MyList<>();
        b.add("Anu");
        String s2 = b.get(0);
        System.out.println("Custom generic class: " + s2);

        OldList c = new OldList();
        c.add("Kiran");
        c.add(25);
        String s3 = (String) c.get(0);
        System.out.println("Custom non-generic class (cast needed): " + s3);
        try {
            String s4 = (String) c.get(1);
            System.out.println(s4);
        } catch (ClassCastException e) {
            System.out.println("Non-generic version fails at runtime: " + e.getMessage());
        }
    }
}
