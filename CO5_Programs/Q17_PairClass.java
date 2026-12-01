class Pair<K, V> {
    private K key;
    private V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey() {
        return key;
    }

    V getValue() {
        return value;
    }
}

class ObjectPair {
    Object key;
    Object value;

    ObjectPair(Object key, Object value) {
        this.key = key;
        this.value = value;
    }
}

public class Q17_PairClass {
    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("Ravi", 85);
        String name = p.getKey();
        int marks = p.getValue();
        System.out.println(name + " scored " + marks);

        ObjectPair op = new ObjectPair("Anu", 90);
        String n = (String) op.key;
        int m = (Integer) op.value;
        System.out.println(n + " scored " + m);

        ObjectPair wrong = new ObjectPair("Kiran", "ninety");
        try {
            int bad = (Integer) wrong.value;
            System.out.println(bad);
        } catch (ClassCastException e) {
            System.out.println("Object version fails only at runtime: " + e.getMessage());
        }
    }
}
