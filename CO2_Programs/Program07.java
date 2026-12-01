class Demo {
    void display() {
        System.out.println("display() without parameter");
    }

    void display(int a) {
        System.out.println("display(int a) with value " + a);
    }
}

public class Program07 {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.display();
        d.display(10);
    }
}
