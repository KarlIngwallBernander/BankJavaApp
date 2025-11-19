public class Main {
    public static void main(String[] args) {
        TransactionService ts = new TransactionService();
        ts.addObserver(new ConsoleLogger());
        ts.addObserver(new EmailNotifier("customer@bank.com"));

        Bank bank = new Bank(ts);

        Account acc1 = new SavingsAccount("A001", 8000, new ProgressiveInterestStrategy());
        Account acc2 = new CheckingAccount("A002", 3000, 15);

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        bank.transfer("A001", "A002", 500);
        bank.applyInterestToAll();

        System.out.println("Savings balance: " + acc1.getBalance());
        System.out.println("Checking balance: " + acc2.getBalance());
    }
}
