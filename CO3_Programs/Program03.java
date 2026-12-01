class FinalDemo {
    final void show() {
        System.out.println("Final show() of FinalDemo");
    }
}

class Test extends FinalDemo {
    void display() {
        System.out.println("display() of Test");
    }
}

public class Program03 {
    public static void main(String[] args) {
        Test t = new Test();
        t.show();
        t.display();
        System.out.println("Test cannot override show() because it is final");
        System.out.println("Compiler gives error: show() cannot override show() in FinalDemo");
        System.out.println("Final method gives same behavior in all subclasses");
    }
}
