import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Q3_LambdaAdvantage {
    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>();
        list1.add("Banana");
        list1.add("Apple");
        list1.add("Cherry");

        List<String> list2 = new ArrayList<>(list1);

        Collections.sort(list1, new Comparator<String>() {
            public int compare(String a, String b) {
                return a.compareTo(b);
            }
        });
        System.out.println("Without lambda: " + list1);

        Collections.sort(list2, (a, b) -> a.compareTo(b));
        System.out.println("With lambda   : " + list2);

        Runnable r = () -> System.out.println("Short code using lambda");
        r.run();
    }
}
