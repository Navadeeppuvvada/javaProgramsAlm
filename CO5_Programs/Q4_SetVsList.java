import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Q4_SetVsList {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Set<String> set = new HashSet<>();

        String[] students = {"Ravi", "Anu", "Kiran", "Anu", "Ravi"};

        for (String s : students) {
            list.add(s);
            set.add(s);
        }

        System.out.println("List (allows duplicates, keeps order): " + list);
        System.out.println("List size = " + list.size());
        System.out.println("List element at index 1 = " + list.get(1));

        System.out.println();
        System.out.println("Set (no duplicates): " + set);
        System.out.println("Set size = " + set.size());
    }
}
