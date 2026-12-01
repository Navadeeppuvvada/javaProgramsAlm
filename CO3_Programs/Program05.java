final class Car {
    void design() {
        System.out.println("Standard Car design");
    }
}

public class Program05 {
    public static void main(String[] args) {
        Car c = new Car();
        c.design();
        System.out.println("SportsCar cannot extend final class Car");
        System.out.println("Compiler enforces this to protect safety and compliance");
        System.out.println("Final class keeps the critical design unchanged");
    }
}
