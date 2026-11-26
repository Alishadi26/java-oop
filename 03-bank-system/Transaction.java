import java.time.LocalDateTime;

/** Immutable record of one balance change. */
public record Transaction(Type type, double amount, double balanceAfter, LocalDateTime time) {
    public enum Type { DEPOSIT, WITHDRAWAL, TRANSFER_IN, TRANSFER_OUT, INTEREST, FEE }

    @Override
    public String toString() {
        return String.format("%-12s %10.2f   balance %10.2f", type, amount, balanceAfter);
    }
}
