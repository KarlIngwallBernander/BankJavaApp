import java.util.ArrayList;
import java.util.List;

public class TransactionService {
    private final List<TransactionObserver> observers = new ArrayList<>();

    public void addObserver(TransactionObserver observer) {
        observers.add(observer);
    }

    public void transfer(Account from, Account to, double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Transfer amount must be positive.");

        from.withdraw(amount);
        to.deposit(amount);

        notifyObservers("Transferred " + amount + " from " + from.getAccountNumber() +
                        " to " + to.getAccountNumber());
    }

    private void notifyObservers(String message) {
        for (TransactionObserver obs : observers) {
            obs.onTransaction(message);
        }
    }
}
