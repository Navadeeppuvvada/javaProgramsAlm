class Demo1 {
    void display() {
        System.out.println("display() of Demo1");
    }
}

class Demo2 extends Demo1 {
    void display() {
        System.out.println("display() of Demo2");
    }

    void showBoth() {
        super.display();
        display();
    }
}

public class Program08 {
    public static void main(String[] args) {
        Demo2 d = new Demo2();
        d.showBoth();
    }
}
