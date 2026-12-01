import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Q9_TreeSetBooks {
    public static void main(String[] args) {
        Set<String> sorted = new TreeSet<>();
        Set<String> unsorted = new HashSet<>();

        String[] books = {"Java", "Algorithms", "Networks", "Compilers", "Databases", "Algorithms"};

        for (String b : books) {
            sorted.add(b);
            unsorted.add(b);
        }

        System.out.println("TreeSet (alphabetical, no duplicates): " + sorted);
        System.out.println("HashSet (no guaranteed order)        : " + unsorted);
    }
}
