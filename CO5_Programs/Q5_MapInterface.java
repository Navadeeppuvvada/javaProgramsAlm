import java.util.HashMap;
import java.util.Map;

public class Q5_MapInterface {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();

        students.put(1, "Ravi");
        students.put(2, "Anu");
        students.put(3, "Kiran");

        System.out.println("Map: " + students);
        System.out.println("Name of ID 2: " + students.get(2));
        System.out.println("Has ID 3? " + students.containsKey(3));
        System.out.println("Has name Anu? " + students.containsValue("Anu"));

        students.put(2, "Meena");
        System.out.println("After updating ID 2: " + students);

        students.remove(1);
        System.out.println("After removing ID 1: " + students);

        for (Map.Entry<Integer, String> e : students.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        System.out.println("Size = " + students.size());
    }
}
