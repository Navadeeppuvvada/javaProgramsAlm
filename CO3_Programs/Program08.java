class Animal {
    Animal getAnimal() {
        System.out.println("Animal object returned");
        return new Animal();
    }
}

class Dog extends Animal {
    Dog getAnimal() {
        System.out.println("Dog object returned");
        return new Dog();
    }
}

public class Program08 {
    public static void main(String[] args) {
        Animal a = new Dog();
        Dog d = new Dog().getAnimal();
        System.out.println("Dog object has been obtained");
    }
}
