public final class Withdrawal extends Transaction {
    public Withdrawal(String id, double amount) {
        super(id, amount);
    }

    @Override
    public String describe() {
        return "Withdrawal of Rs." + getAmount() + " (ID: " + getId() + ")";
    }
}
