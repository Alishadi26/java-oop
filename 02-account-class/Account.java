import java.util.Date;

/**
 * Bank account (Liang, Intro to Java Programming, Exercise 9.7).
 * Concepts: encapsulation, a static field shared by all accounts, input validation.
 */
public class Account {
    private int id;
    private double balance;
    private static double annualInterestRate = 0;   // percent, e.g. 4.5 = 4.5%, same for everyone
    private final Date dateCreated;

    public Account() { this(0, 0); }

    public Account(int id, double balance) {
        if (balance < 0) throw new IllegalArgumentException("Initial balance can't be negative");
        this.id = id;
        this.balance = balance;
        this.dateCreated = new Date();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getBalance() { return balance; }
    public Date getDateCreated() { return new Date(dateCreated.getTime()); }   // defensive copy

    public static double getAnnualInterestRate() { return annualInterestRate; }
    public static void setAnnualInterestRate(double rate) {
        if (rate < 0) throw new IllegalArgumentException("Rate can't be negative");
        annualInterestRate = rate;
    }

    public double getMonthlyInterestRate() { return annualInterestRate / 12; }
    public double getMonthlyInterest() { return balance * getMonthlyInterestRate() / 100; }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (amount > balance) throw new IllegalStateException("Insufficient funds");
        balance -= amount;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
    }
}
