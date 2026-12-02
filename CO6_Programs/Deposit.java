// A permitted subclass must be final, sealed, or non-sealed.
public final class Deposit extends Transaction {
    public Deposit(String id, double amount) {
        super(id, amount);
    }

    @Override
    public String describe() {
        return "Deposit of Rs." + getAmount() + " (ID: " + getId() + ")";
    }
}
