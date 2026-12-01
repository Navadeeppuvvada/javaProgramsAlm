import java.io.FileReader;
import java.io.IOException;

public class Q1_DivideByZero {
    public static void main(String[] args) {
        System.out.println("Unchecked exception example");
        try {
            int a = 10;
            int b = 0;
            int result = a / b;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Checked exception example");
        try {
            FileReader fr = new FileReader("nofile.txt");
            fr.close();
        } catch (IOException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
