/**
 * Q2: Sealed class hierarchy Transaction -> Deposit, Withdrawal.
 *
 * HOW SEALED RESTRICTS EXTENSION:
 * Try uncommenting the class below. The compiler gives an error like:
 *   "class is not allowed to extend sealed class: Transaction
 *    (as it is not listed in its 'permits' clause)"
 *
 *   // final class Transfer extends Transaction {          // COMPILE ERROR
 *   //     Transfer(String id, double amt) { super(id, amt); }
 *   //     public String describe() { return "Transfer"; }
 *   // }
 *
 * SECURITY ANALYSIS:
 * 1. Closed set of types: only Deposit and Withdrawal can ever exist. No developer,
 *    library or attacker-modified code can add e.g. "FreeMoney" or "Refund" types
 *    that bypass business rules.
 * 2. Exhaustive handling: with pattern-matching switch, the compiler knows every
 *    possible subtype, so no unknown transaction type can reach processing logic
 *    (no silent "default" that accepts anything).
 * 3. Controlled evolution: adding a new transaction type requires editing the
 *    'permits' clause of Transaction itself -> a deliberate, reviewable change.
 * 4. Subclasses are final -> their behaviour (e.g. how money moves) cannot be
 *    overridden by further subclassing.
 * 5. Enforced at compile time AND at runtime (JVM checks the permits list when
 *    loading classes), so tampering via separately compiled classes fails.
 */
public class Q2_SealedBanking {

    // Java 17-compatible: instanceof pattern matching (switch patterns are final only in Java 21)
    static double applyToBalance(double balance, Transaction t) {
        if (t instanceof Deposit) {
            return balance + t.getAmount();
        } else if (t instanceof Withdrawal) {
            if (t.getAmount() > balance) {
                System.out.println("  ! Insufficient funds for " + t.getId());
                return balance;
            }
            return balance - t.getAmount();
        }
        // Unreachable in practice: sealed hierarchy guarantees only the two types above
        throw new IllegalStateException("Unknown transaction type");
    }

    public static void main(String[] args) {
        double balance = 5000.0;

        Transaction[] txns = {
            new Deposit("T1", 2000),
            new Withdrawal("T2", 1500),
            new Withdrawal("T3", 10000)   // will fail: insufficient funds
        };

        System.out.println("Opening balance: " + balance);
        for (Transaction t : txns) {
            System.out.println(t.describe());
            balance = applyToBalance(balance, t);
            System.out.println("  Balance now: " + balance);
        }

        // Reflection can confirm the restriction:
        System.out.println("\nIs Transaction sealed? " + Transaction.class.isSealed());
        for (Class<?> c : Transaction.class.getPermittedSubclasses()) {
            System.out.println("Permitted subclass: " + c.getSimpleName());
        }
    }
}
