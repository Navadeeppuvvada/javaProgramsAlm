class Test {
    Test() {
        System.out.println("I am default");
    }

    Test(int length, int breadth) {
        this();
        System.out.println("Multiplication: " + (length * breadth));
    }
}

public class Program04 {
    public static void main(String[] args) {
        Test t = new Test(4, 5);
    }
}
