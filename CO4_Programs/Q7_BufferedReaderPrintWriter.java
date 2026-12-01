import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class Q7_BufferedReaderPrintWriter {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"));
             PrintWriter pw = new PrintWriter("output.txt")) {

            String line;
            while ((line = br.readLine()) != null) {
                pw.println(line.toUpperCase());
            }
            System.out.println("Data copied from input.txt to output.txt");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
