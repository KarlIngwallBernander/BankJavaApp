public class CheckingAccount extends Account {
    private final double withdrawalFee;

    public CheckingAccount(String accountNumber, double balance, double withdrawalFee) {
        super(accountNumber, balance);
        this.withdrawalFee = withdrawalFee;
    }

    @Override
    public void withdraw(double amount) {
        double total = amount + withdrawalFee;
        if (total > balance) throw new IllegalArgumentException("Insufficient funds in checking account.");
        balance -= total;
    }
}
