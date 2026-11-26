public class Tests {
    static int passed = 0;
    static void check(boolean ok, String name) { if (!ok) throw new AssertionError("FAILED: " + name); passed++; }
    static boolean close(double x, double y) { return Math.abs(x - y) < 1e-9; }

    public static void main(String[] args) throws Exception {
        Bank bank = new Bank("Test");
        CheckingAccount c = bank.open(new CheckingAccount("C", 100, 50));
        SavingsAccount s = bank.open(new SavingsAccount("S", 1200, 12));

        c.withdraw(140);
        check(close(c.getBalance(), -40), "checking can use overdraft");
        try { c.withdraw(20); check(false, "overdraft limit"); }
        catch (InsufficientFundsException e) { check(close(e.getShortBy(), 10), "overdraft limit enforced, short by 10"); }

        try { s.withdraw(1201); check(false, "savings never negative"); }
        catch (InsufficientFundsException e) { check(close(s.getBalance(), 1200), "savings unchanged after failed withdraw"); }

        double before = bank.totalDeposits();
        bank.transfer(s.getNumber(), c.getNumber(), 200);
        check(close(bank.totalDeposits(), before), "transfer conserves money");
        check(close(c.getBalance(), 160) && close(s.getBalance(), 1000), "transfer moves money");

        try { bank.transfer(c.getNumber(), s.getNumber(), 10_000); check(false, "big transfer"); }
        catch (InsufficientFundsException e) { check(close(c.getBalance(), 160) && close(s.getBalance(), 1000), "failed transfer is atomic"); }

        c.withdraw(200);                     // -40 → fee at month end
        bank.runMonthEnd();
        check(close(c.getBalance(), -40 - CheckingAccount.OVERDRAFT_FEE), "overdraft fee charged");
        check(close(s.getBalance(), 1010), "1% monthly interest paid");

        BankAccount poly = s;                // polymorphism through the base type
        check(poly.getType().equals("Savings"), "dynamic dispatch");
        check(c.getHistory().size() == 5, "history recorded");
        try { c.getHistory().clear(); check(false, "history immutable"); }
        catch (UnsupportedOperationException e) { check(true, "history is read-only"); }
        try { c.deposit(-1); check(false, "neg deposit"); }
        catch (IllegalArgumentException e) { check(true, "negative deposit rejected"); }
        check(bank.accountsByBalance().get(0) == s, "sorted by balance");

        System.out.println("Bank system: " + passed + " checks passed ✅");
    }
}
