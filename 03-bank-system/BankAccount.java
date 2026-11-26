import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Base class for every account type.
 * Concepts: abstraction (abstract methods), encapsulation (balance only changes through methods),
 * the template method pattern (withdraw() uses each subclass's own rule).
 */
public abstract class BankAccount {
    private static int nextNumber = 1000;

    private final int number;
    private final String owner;
    private double balance;
    private final List<Transaction> history = new ArrayList<>();

    protected BankAccount(String owner, double initialDeposit) {
        if (owner == null || owner.isBlank()) throw new IllegalArgumentException("Owner is required");
        if (initialDeposit < 0) throw new IllegalArgumentException("Initial deposit can't be negative");
        this.number = nextNumber++;
        this.owner = owner;
        if (initialDeposit > 0) record(Transaction.Type.DEPOSIT, initialDeposit);
    }

    // ---- what each subclass must define -------------------------------------------
    /** Largest amount this account allows to be withdrawn right now. */
    protected abstract double availableToWithdraw();

    /** Runs once a month: interest, fees, … (polymorphic). */
    public abstract void monthEnd();

    public abstract String getType();

    // ---- shared behavior -----------------------------------------------------------
    public void deposit(double amount) {
        requirePositive(amount);
        record(Transaction.Type.DEPOSIT, amount);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        requirePositive(amount);
        if (amount > availableToWithdraw()) throw new InsufficientFundsException(amount - availableToWithdraw());
        record(Transaction.Type.WITHDRAWAL, -amount);
    }

    /** Moves money atomically: either both sides change or neither does. */
    public void transferTo(BankAccount target, double amount) throws InsufficientFundsException {
        if (target == this) throw new IllegalArgumentException("Can't transfer to the same account");
        requirePositive(amount);
        if (amount > availableToWithdraw()) throw new InsufficientFundsException(amount - availableToWithdraw());
        record(Transaction.Type.TRANSFER_OUT, -amount);
        target.record(Transaction.Type.TRANSFER_IN, amount);
    }

    protected final void record(Transaction.Type type, double signedAmount) {
        balance += signedAmount;
        history.add(new Transaction(type, Math.abs(signedAmount), balance, LocalDateTime.now()));
    }

    private static void requirePositive(double amount) {
        if (!(amount > 0)) throw new IllegalArgumentException("Amount must be positive");
    }

    public int getNumber() { return number; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }
    public List<Transaction> getHistory() { return Collections.unmodifiableList(history); }

    @Override
    public String toString() {
        return String.format("#%d %-9s %-12s $%,10.2f", number, getType(), owner, balance);
    }
}
