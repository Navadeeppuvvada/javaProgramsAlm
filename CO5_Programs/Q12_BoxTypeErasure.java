class Box<T> {
    private T item;

    void set(T item) {
        this.item = item;
    }

    T get() {
        return item;
    }
}

public class Q12_BoxTypeErasure {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        Box<Integer> intBox = new Box<>();

        stringBox.set("Hello");
        intBox.set(100);

        System.out.println("String box: " + stringBox.get());
        System.out.println("Integer box: " + intBox.get());
        System.out.println("Same class at runtime? " + (stringBox.getClass() == intBox.getClass()));

        Box rawBox = stringBox;
        rawBox.set(999);

        try {
            String s = stringBox.get();
            System.out.println(s);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException at runtime: " + e.getMessage());
        }
    }
}
