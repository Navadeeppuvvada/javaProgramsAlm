/**
 * Sealed base class: ONLY Deposit and Withdrawal are permitted to extend it.
 * (Sealed classes: Java 17. All permitted subclasses must be in the same package/module.)
 */
public abstract sealed class Transaction permits Deposit, Withdrawal {
    private final String id;
    private final double amount;

    protected Transaction(String id, double amount) {
        this.id = id;
        this.amount = amount;
    }

    public String getId()      { return id; }
    public double getAmount()  { return amount; }

    public abstract String describe();
}
