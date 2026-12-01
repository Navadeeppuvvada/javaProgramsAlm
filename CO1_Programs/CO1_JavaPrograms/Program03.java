import java.util.Scanner;

public class Program03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correct = "java123";
        String password = "";
        int attempts = 0;
        while (!password.equals(correct)) {
            System.out.print("Enter password: ");
            password = sc.nextLine();
            attempts++;
            if (!password.equals(correct)) {
                System.out.println("Wrong password, try again");
            }
        }
        System.out.println("Login successful after " + attempts + " attempt(s)");
         sc.close();
    }
}
