import java.util.HashSet;
import java.util.Set;

public class Q8_HashSetNoDuplicates {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();

        System.out.println("Add Ravi : " + set.add("Ravi"));
        System.out.println("Add Anu  : " + set.add("Anu"));
        System.out.println("Add Ravi again : " + set.add("Ravi"));

        System.out.println("Set = " + set);
        System.out.println("Size = " + set.size());
    }
}
