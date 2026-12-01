import java.util.HashMap;
import java.util.Map;

public class Q14_BankAccountMap {
    public static void main(String[] args) {
        Map<Integer, Double> accounts = new HashMap<>();

        accounts.put(1001, 5000.0);
        accounts.put(1002, 12000.50);
        accounts.put(1003, 750.25);

        int accNo = 1002;
        if (accounts.containsKey(accNo)) {
            System.out.println("Balance of account " + accNo + " = " + accounts.get(accNo));
        } else {
            System.out.println("Account not found");
        }

        System.out.println();
        System.out.println("Adding account 1002 again with balance 300.0");
        accounts.put(1002, 300.0);
        System.out.println("Balance of account 1002 now = " + accounts.get(1002));
        System.out.println("Total accounts = " + accounts.size());
    }
}
