import java.util.Scanner;

interface PaymentGateway {
    void processPayment();
}

class CreditCardGateway implements PaymentGateway {
    public void processPayment() {
        System.out.println("Payment processed using Credit Card");
    }
}

class UPIGateway implements PaymentGateway {
    public void processPayment() {
        System.out.println("Payment processed using UPI");
    }
}

public class Program13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose payment method: 1.Credit Card 2.UPI");
        int choice = sc.nextInt();
        PaymentGateway pg;
        if (choice == 1) {
            pg = new CreditCardGateway();
        } else {
            pg = new UPIGateway();
        }
        pg.processPayment();
    }
}
