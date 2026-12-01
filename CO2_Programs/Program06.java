class Parent {
    int x = 10;

    void show() {
        System.out.println("Parent show method");
    }
}

class Child extends Parent {
    int x = 20;

    void show() {
        System.out.println("Child show method");
    }

    void display() {
        System.out.println("this.x = " + this.x);
        System.out.println("super.x = " + super.x);
        this.show();
        super.show();
    }
}

public class Program06 {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}
