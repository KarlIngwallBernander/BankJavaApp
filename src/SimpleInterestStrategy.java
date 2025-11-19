public class SimpleInterestStrategy implements InterestStrategy {
    private final double rate;

    public SimpleInterestStrategy(double rate) {
        this.rate = rate;
    }

    @Override
    public double calculateInterest(double balance) {
        return balance * rate;
    }
}