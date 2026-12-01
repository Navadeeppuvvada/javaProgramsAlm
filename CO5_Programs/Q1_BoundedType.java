class NumberBox<T extends Number> {
    private T value;

    NumberBox(T value) {
        this.value = value;
    }

    double doubleValue() {
        return value.doubleValue();
    }

    void show() {
        System.out.println("Value = " + value + ", as double = " + value.doubleValue());
    }
}

public class Q1_BoundedType {
    public static void main(String[] args) {
        NumberBox<Integer> a = new NumberBox<>(25);
        NumberBox<Double> b = new NumberBox<>(7.5);
        NumberBox<Long> c = new NumberBox<>(40L);

        a.show();
        b.show();
        c.show();

        System.out.println("Sum = " + (a.doubleValue() + b.doubleValue() + c.doubleValue()));
    }
}
