import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, Account> accounts;
    private TransactionService transactionService;

    public Bank(TransactionService transactionService) {
        this.transactionService = transactionService;
        this.accounts = new HashMap<>();
    }

    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public void transfer(String from, String to, double amount) {
        Account a1 = accounts.get(from);
        Account a2 = accounts.get(to);

        if (a1 == null || a2 == null)
            throw new IllegalArgumentException("Invalid account number.");

        transactionService.transfer(a1, a2, amount);
    }

    public void applyInterestToAll() {
        for (Account acc : accounts.values()) {
            if (acc instanceof SavingsAccount savings) {
                savings.applyInterest();
            }
        }
    }
}
