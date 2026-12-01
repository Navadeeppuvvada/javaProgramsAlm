import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Q20_MapIterator {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Ravi");
        map.put(2, "Anu");
        map.put(3, "Kiran");

        System.out.println("Iterating over keys");
        Iterator<Integer> keyIt = map.keySet().iterator();
        while (keyIt.hasNext()) {
            System.out.println(keyIt.next());
        }

        System.out.println();
        System.out.println("Iterating over values");
        Iterator<String> valueIt = map.values().iterator();
        while (valueIt.hasNext()) {
            System.out.println(valueIt.next());
        }

        System.out.println();
        System.out.println("Iterating over key-value pairs");
        Iterator<Map.Entry<Integer, String>> entryIt = map.entrySet().iterator();
        while (entryIt.hasNext()) {
            Map.Entry<Integer, String> e = entryIt.next();
            System.out.println(e.getKey() + " -> " + e.getValue());
            if (e.getKey() == 2) {
                entryIt.remove();
            }
        }

        System.out.println();
        System.out.println("Map after removing key 2 using iterator: " + map);
    }
}
