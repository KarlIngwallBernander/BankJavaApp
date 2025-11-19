public class SavingsAccount extends Account {
    private final InterestStrategy interestStrategy;

    public SavingsAccount(String accountNumber, double balance, InterestStrategy interestStrategy) {
        super(accountNumber, balance);
        this.interestStrategy = interestStrategy;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance) throw new IllegalArgumentException("Insufficient funds in savings account.");
        balance -= amount;
    }

    public void applyInterest() {
        balance += interestStrategy.calculateInterest(balance);
    }
}
