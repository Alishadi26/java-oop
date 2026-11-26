public class Main {
    public static void main(String[] args) {
        Account account = new Account(1122, 20000);
        Account.setAnnualInterestRate(4.5);

        account.withdraw(2500);
        account.deposit(3000);

        System.out.printf("Account ID:       %d%n", account.getId());
        System.out.printf("Balance:          $%,.2f%n", account.getBalance());
        System.out.printf("Monthly interest: $%,.2f%n", account.getMonthlyInterest());
        System.out.println("Date created:     " + account.getDateCreated());
    }
}
