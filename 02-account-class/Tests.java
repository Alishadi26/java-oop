public class Tests {
    static int passed = 0;
    static void check(boolean ok, String name) { if (!ok) throw new AssertionError("FAILED: " + name); passed++; }
    static boolean close(double x, double y) { return Math.abs(x - y) < 1e-9; }

    public static void main(String[] args) {
        Account a = new Account(1122, 20000);
        Account.setAnnualInterestRate(4.5);
        a.withdraw(2500);
        a.deposit(3000);
        check(close(a.getBalance(), 20500), "balance after withdraw + deposit");
        check(close(a.getMonthlyInterest(), 76.875), "monthly interest");

        Account b = new Account(2, 100);
        check(close(b.getMonthlyInterestRate(), 0.375), "rate is shared (static)");

        try { b.withdraw(500); check(false, "overdraw"); } catch (IllegalStateException e) { check(true, "overdraw blocked"); }
        try { b.deposit(-5); check(false, "negative deposit"); } catch (IllegalArgumentException e) { check(true, "negative deposit blocked"); }
        check(close(b.getBalance(), 100), "failed operations don't change balance");

        System.out.println("Account: " + passed + " checks passed ✅");
    }
}
