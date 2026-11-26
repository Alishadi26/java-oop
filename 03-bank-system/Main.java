public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("Nile Bank");
        CheckingAccount ali = bank.open(new CheckingAccount("Ali", 1_000, 500));
        SavingsAccount sara = bank.open(new SavingsAccount("Sara", 10_000, 6));

        try {
            ali.withdraw(1_300);                              // dips into overdraft
            bank.transfer(sara.getNumber(), ali.getNumber(), 2_000);
            sara.withdraw(50_000);                            // fails
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        bank.runMonthEnd();

        System.out.println("\n=== " + bank.getName() + " ===");
        bank.accountsByBalance().forEach(System.out::println);
        System.out.printf("Total deposits: $%,.2f%n", bank.totalDeposits());

        System.out.println("\nHistory of " + ali.getOwner() + ":");
        ali.getHistory().forEach(t -> System.out.println("  " + t));
    }
}
