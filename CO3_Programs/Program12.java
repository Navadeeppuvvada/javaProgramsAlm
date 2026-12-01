abstract class Bank {
    abstract double interestRate();
}

class SBI extends Bank {
    double interestRate() {
        return 7.5;
    }
}

public class Program12 {
    public static void main(String[] args) {
        Bank b = new SBI();
        System.out.println("SBI interest rate: " + b.interestRate() + "%");
        System.out.println("Abstract class Bank cannot be instantiated directly");
    }
}
