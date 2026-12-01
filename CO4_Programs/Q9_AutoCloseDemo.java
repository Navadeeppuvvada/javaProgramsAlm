class MyResource implements AutoCloseable {
    MyResource() {
        System.out.println("Resource opened");
    }

    void use() {
        System.out.println("Resource is being used");
    }

    public void close() {
        System.out.println("Resource closed automatically");
    }
}

public class Q9_AutoCloseDemo {
    public static void main(String[] args) {
        try (MyResource r = new MyResource()) {
            r.use();
            throw new RuntimeException("Something went wrong inside try");
        } catch (RuntimeException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println();

        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("input.txt"))) {
            System.out.println("First line: " + br.readLine());
        } catch (java.io.IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("BufferedReader closed automatically, no close() written");
    }
}
