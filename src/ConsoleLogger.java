public class ConsoleLogger implements TransactionObserver {
    @Override
    public void onTransaction(String message) {
        System.out.println("[LOG] " + message);
    }
}