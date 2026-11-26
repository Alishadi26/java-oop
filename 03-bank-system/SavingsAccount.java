/** Earns monthly interest; can never go below zero. */
public class SavingsAccount extends BankAccount {
    private final double annualRatePercent;

    public SavingsAccount(String owner, double initialDeposit, double annualRatePercent) {
        super(owner, initialDeposit);
        if (annualRatePercent < 0) throw new IllegalArgumentException("Rate can't be negative");
        this.annualRatePercent = annualRatePercent;
    }

    @Override
    protected double availableToWithdraw() { return getBalance(); }

    @Override
    public void monthEnd() {
        double interest = getBalance() * annualRatePercent / 100 / 12;
        if (interest > 0) record(Transaction.Type.INTEREST, interest);
    }

    @Override
    public String getType() { return "Savings"; }

    public double getAnnualRatePercent() { return annualRatePercent; }
}
