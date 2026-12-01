final class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

public class Program02 {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.start();
        System.out.println("Vehicle is final, so class Car cannot extend Vehicle");
        System.out.println("Compiler gives error: cannot inherit from final Vehicle");
        System.out.println("Final keeps the design of Vehicle unchanged");
    }
}
