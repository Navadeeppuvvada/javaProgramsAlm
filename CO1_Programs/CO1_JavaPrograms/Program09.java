import java.util.Scanner;

public class Program09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] words = new String[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter string " + (i + 1) + ": ");
            words[i] = sc.nextLine();
        }

        int length = 0;
        for (String w : words) {
            length++;
        }
        System.out.println("Length of the array: " + length);

        boolean found = false;
        for (String w : words) {
            if (w.equals("OOPS")) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("OOPS word is present, it will not be printed");
        }

        for (String w : words) {
            if (w.equals("OOPS")) {
                continue;
            }
            System.out.println(w);
        }
    sc.close();
    }
}
