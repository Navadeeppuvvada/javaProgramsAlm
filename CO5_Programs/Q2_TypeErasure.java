import java.util.ArrayList;
import java.util.List;

public class Q2_TypeErasure {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        List<Integer> numbers = new ArrayList<>();

        names.add("Ravi");
        numbers.add(10);

        System.out.println("Class of names   : " + names.getClass().getName());
        System.out.println("Class of numbers : " + numbers.getClass().getName());
        System.out.println("Same class at runtime? " + (names.getClass() == numbers.getClass()));
    }
}
