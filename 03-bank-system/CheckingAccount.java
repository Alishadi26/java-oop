/** Everyday account: may go below zero up to an overdraft limit, pays a fee while negative. */
public class CheckingAccount extends BankAccount {
    public static final double OVERDRAFT_FEE = 25.0;
    private final double overdraftLimit;

    public CheckingAccount(String owner, double initialDeposit, double overdraftLimit) {
        super(owner, initialDeposit);
        if (overdraftLimit < 0) throw new IllegalArgumentException("Overdraft limit can't be negative");
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    protected double availableToWithdraw() { return getBalance() + overdraftLimit; }

    @Override
    public void monthEnd() {
        if (getBalance() < 0) record(Transaction.Type.FEE, -OVERDRAFT_FEE);
    }

    @Override
    public String getType() { return "Checking"; }

    public double getOverdraftLimit() { return overdraftLimit; }
}
