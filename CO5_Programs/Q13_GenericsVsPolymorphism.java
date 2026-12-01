class Printer<T> {
    void print(T item) {
        System.out.println("Printing: " + item);
    }
}

class Animal {
    void sound() {
        System.out.println("Some sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Q13_GenericsVsPolymorphism {
    public static void main(String[] args) {
        Printer<String> p1 = new Printer<>();
        Printer<Integer> p2 = new Printer<>();
        p1.print("Hello");
        p2.print(500);

        System.out.println();

        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.sound();
        a2.sound();
    }
}
