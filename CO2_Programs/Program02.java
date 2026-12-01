class Person {
    String name;
    int age;

    Person(String name) {
        this.name = name;
        System.out.println("Name: " + name);
    }

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Program02 {
    public static void main(String[] args) {
        Person p1 = new Person("Avinash");
        Person p2 = new Person("Ravi", 20);
    }
}
