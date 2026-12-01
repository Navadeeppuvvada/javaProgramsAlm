import java.util.HashMap;
import java.util.Map;

public class Q11_HashMapCollision {
    public static void main(String[] args) {
        String id1 = "Aa";
        String id2 = "BB";

        System.out.println("hashCode of " + id1 + " = " + id1.hashCode());
        System.out.println("hashCode of " + id2 + " = " + id2.hashCode());
        System.out.println("Same hashCode? " + (id1.hashCode() == id2.hashCode()));
        System.out.println("equals()? " + id1.equals(id2));

        Map<String, String> students = new HashMap<>();
        students.put(id1, "Ravi");
        students.put(id2, "Anu");
        students.put("CS101", "Kiran");

        System.out.println();
        System.out.println("Map size = " + students.size());
        System.out.println("Student " + id1 + " = " + students.get(id1));
        System.out.println("Student " + id2 + " = " + students.get(id2));
        System.out.println("Student CS101 = " + students.get("CS101"));
    }
}
