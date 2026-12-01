class Bank {
    static double interestRate;

    static {
        interestRate = 6.5;
        System.out.println("Static block executed");
    }

    Bank() {
        System.out.println("Account Created");
    }
}

public class Program13 {
    public static void main(String[] args) {
        Bank b1 = new Bank();
        Bank b2 = new Bank();
        Bank b3 = new Bank();
        System.out.println("Interest Rate: " + Bank.interestRate);
    }
}
