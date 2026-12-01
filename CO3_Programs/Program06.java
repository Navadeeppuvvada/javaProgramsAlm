class Parent {
    Number getValue() {
        return 10.5;
    }
}

class Child extends Parent {
    Integer getValue() {
        return 20;
    }
}

public class Program06 {
    public static void main(String[] args) {
        Parent p = new Parent();
        Child c = new Child();
        System.out.println("Parent value: " + p.getValue());
        System.out.println("Child value: " + c.getValue());
        Integer i = c.getValue();
        System.out.println("Integer without casting: " + i);
    }
}
