/** Checked exception: the caller must handle a failed withdrawal explicitly. */
public class InsufficientFundsException extends Exception {
    private final double shortBy;

    public InsufficientFundsException(double shortBy) {
        super(String.format("Insufficient funds: short by $%.2f", shortBy));
        this.shortBy = shortBy;
    }

    public double getShortBy() { return shortBy; }
}
