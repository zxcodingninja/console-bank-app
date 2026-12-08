package bank;

public final class CheckingAccount extends BankAccount   {

    public CheckingAccount(String firstName, String lastName, double initialBalance, String accountType, double rate, double monthlyFee, char accountTier) {
        super(firstName, lastName, initialBalance, accountType, rate, monthlyFee, accountTier);
    }

    @Override
    public String getAccountCategory() {
        return "Daily Banking";
    }


}
