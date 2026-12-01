final class BankAccount {
    double balance = 1000;

    void showBalance() {
        System.out.println("Balance: " + balance);
    }
}

public class Program04 {
    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.showBalance();
        System.out.println("SavingsAccount cannot extend BankAccount");
        System.out.println("Compiler gives error: cannot inherit from final BankAccount");
        System.out.println("Final class stops misuse and changes in inheritance");
    }
}
