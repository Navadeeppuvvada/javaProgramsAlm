class Person {
    Person() {
        System.out.println("I am Person constructor");
    }
}

class Student extends Person {
    Student() {
        System.out.println("I am student constructor");
    }
}

public class Program09 {
    public static void main(String[] args) {
        Student s = new Student();
    }
}
