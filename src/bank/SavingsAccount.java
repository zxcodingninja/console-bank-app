package bank;

public sealed  class SavingsAccount extends BankAccount permits PremiumSavingsAccount{
    private double minimumBalance;


    public SavingsAccount(String firstName, String lastName, double initialBalance, String accountType, double rate, double monthlyFee, char accountTier, double minimumBalance) {
        super(firstName, lastName, initialBalance, accountType, rate, monthlyFee, accountTier);
        this.minimumBalance = minimumBalance;
    }

    public void setMinimumBalance(double minimumBalance) {
        this.minimumBalance = minimumBalance;
    }


    public double getMinimumBalance() {
        return minimumBalance;
    }

    @Override
    public boolean withdraw(double amount) {
        if((balance - amount) < minimumBalance) {
            System.out.println("Your balance after withdraw is lower too low. Please, keep balance at least at " + minimumBalance+"$");
            return false;
        } else return super.withdraw(amount);
    }

    @Override
    public String getAccountCategory() {
        return "Long-Term Savings";
    }

}
