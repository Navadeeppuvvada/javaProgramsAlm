class Counter {
    static int count = 0;

    Counter() {
        count++;
    }

    static void increment() {
        count++;
    }
}

public class Program12 {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter.increment();
        Counter.increment();
        System.out.println("Final value of count: " + Counter.count);
    }
}
