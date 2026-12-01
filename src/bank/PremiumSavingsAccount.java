package bank;

public final class PremiumSavingsAccount extends SavingsAccount {


    private double cashbackRate;

    public PremiumSavingsAccount(String firstName, String lastName, double initialBalance, String accountType, double rate, double monthlyFee, char accountTier, double minimumBalance, double cashbackRate) {
        super(firstName, lastName, initialBalance, accountType, rate, monthlyFee, accountTier, minimumBalance);
        this.cashbackRate = cashbackRate;
    }


    @Override
    public double calculateAnnualProfit() {
       return super.calculateAnnualProfit() + (balance*(cashbackRate/100));
    }
    public double getCashbackRate() {
        return cashbackRate;
    }

    public void setCashbackRate(double cashbackRate) {
        this.cashbackRate = cashbackRate;
    }
}
