import java.util.Scanner;

public class Program06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        String result = (marks >= 40) ? "Passed" : "Failed";
        System.out.println("Student has " + result);
         sc.close();
    }
}
