import java.util.Scanner;

public class Program02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 5000;
        while (balance > 0) {
            System.out.println("Balance: " + balance);
            System.out.print("Enter amount to withdraw: ");
            int amount = sc.nextInt();
            if (amount <= 0) {
                System.out.println("Invalid amount");
            } else if (amount > balance) {
                System.out.println("Insufficient balance");
            } else {
                balance = balance - amount;
                System.out.println("Withdrawn: " + amount);
            }
        }
        System.out.println("Balance is zero. No more withdrawals");
         sc.close();
    }
}
