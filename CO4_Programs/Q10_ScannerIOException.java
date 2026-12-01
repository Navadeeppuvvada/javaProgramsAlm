import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Q10_ScannerIOException {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("missing.txt"));
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        } catch (IOException e) {
            System.out.println("IOException happened: " + e.getMessage());
            System.out.println("Reason: the file does not exist or cannot be opened");
        }

        try (Scanner sc = new Scanner(new File("input.txt"))) {
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            System.out.println("Problem while reading: " + sc.ioException());
        } catch (IOException e) {
            System.out.println("IOException happened: " + e.getMessage());
        }
    }
}
