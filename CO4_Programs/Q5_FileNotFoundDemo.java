import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Q5_FileNotFoundDemo {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("missing.txt");
            fr.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO problem: " + e.getMessage());
        }
    }
}
