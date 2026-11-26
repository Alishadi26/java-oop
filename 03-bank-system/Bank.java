import java.util.*;

/** Manages many accounts through the BankAccount abstraction, without caring about the concrete type. */
public class Bank {
    private final String name;
    private final Map<Integer, BankAccount> accounts = new LinkedHashMap<>();

    public Bank(String name) { this.name = name; }

    public <T extends BankAccount> T open(T account) {
        accounts.put(account.getNumber(), account);
        return account;
    }

    public BankAccount find(int number) {
        BankAccount a = accounts.get(number);
        if (a == null) throw new NoSuchElementException("No account #" + number);
        return a;
    }

    public void transfer(int from, int to, double amount) throws InsufficientFundsException {
        find(from).transferTo(find(to), amount);
    }

    /** Polymorphism: every account runs its own month-end rule. */
    public void runMonthEnd() { accounts.values().forEach(BankAccount::monthEnd); }

    public double totalDeposits() {
        return accounts.values().stream().mapToDouble(BankAccount::getBalance).sum();
    }

    public List<BankAccount> accountsByBalance() {
        List<BankAccount> list = new ArrayList<>(accounts.values());
        list.sort(Comparator.comparingDouble(BankAccount::getBalance).reversed());
        return list;
    }

    public String getName() { return name; }
    public int size() { return accounts.size(); }
}
