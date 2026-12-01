import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q4_FinallyDemo {
    public static void main(String[] args) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader("input.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            int x = 10 / 0;
        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Math problem: " + e.getMessage());
        } finally {
            try {
                if (br != null) {
                    br.close();
                    System.out.println("File closed in finally block");
                }
            } catch (IOException e) {
                System.out.println("Error while closing: " + e.getMessage());
            }
        }
    }
}
