class InvalidTransactionException extends Exception {
    InvalidTransactionException(String message) {
        super(message);
    }
}

class Account {
    private double balance;

    Account(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Amount must be positive: " + amount);
        }
        balance = balance + amount;
        System.out.println("Deposited " + amount + ", balance = " + balance);
    }

    void withdraw(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Amount must be positive: " + amount);
        }
        if (amount > balance) {
            throw new InvalidTransactionException("Insufficient balance. Balance = " + balance + ", asked = " + amount);
        }
        balance = balance - amount;
        System.out.println("Withdrew " + amount + ", balance = " + balance);
    }
}

public class Q3_BankingSystem {
    public static void main(String[] args) {
        Account acc = new Account(1000);

        try {
            acc.deposit(500);
            acc.withdraw(200);
            acc.withdraw(5000);
        } catch (InvalidTransactionException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }

        try {
            acc.deposit(-100);
        } catch (InvalidTransactionException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }
    }
}
