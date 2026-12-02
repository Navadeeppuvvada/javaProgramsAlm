interface Payment {
    void pay();
    default void payment(){
        System.out.print("Java ");
    }
}

class CreditCard implements Payment {
    public void pay() {
        System.out.println("Paid using Credit Card");
    }
}

class UPI implements Payment {
    public void pay() {
        System.out.println("Paid using UPI");
    }
}

public class Program14 {
    public static void main(String[] args) {
        Payment p;
        p = new CreditCard();
        p.pay();
        p = new UPI();
        p.pay();
    }
}
