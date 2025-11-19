public class EmailNotifier implements TransactionObserver {
    private final String email;

    public EmailNotifier(String email) {
        this.email = email;
    }

    @Override
    public void onTransaction(String message) {
        System.out.println("Email to " + email + ": " + message);
    }
}