public class ProgressiveInterestStrategy implements InterestStrategy {
    @Override
    public double calculateInterest(double balance) {
        if (balance < 5000) return balance * 0.02;
        else if (balance < 20000) return balance * 0.03;
        else return balance * 0.04;
    }
}