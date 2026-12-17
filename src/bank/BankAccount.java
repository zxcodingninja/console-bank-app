package bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public abstract sealed class BankAccount permits SavingsAccount, CheckingAccount {

    public abstract String getAccountCategory();

    private String firstName;
    private String lastName;
    protected double balance;
    private double rate;
    private String accountType;
    private double monthlyFee;
    private char accountTier;
    private final List<Double> transactionHistory = new ArrayList<>();


    public BankAccount(String firstName, String lastName, double initialBalance, String accountType, double rate, double monthlyFee, char accountTier) {
        this.firstName = formatName(firstName);
        this.lastName = formatName(lastName);
        this.balance = initialBalance;
        this.accountType = accountType;
        this.rate = rate;
        this.monthlyFee = monthlyFee;
        this.accountTier = accountTier;

    }

    private String formatName(String name) {
        String trimmedName = name.trim().toLowerCase();
        if (trimmedName.isEmpty()) return "";
        return trimmedName.substring(0, 1).toUpperCase() + trimmedName.substring(1);
    }

    public void deposit(double amount) {
        this.balance += amount;

        System.out.println("Deposited: $" + amount + ". New balance: $" + this.balance);
        recordTransaction(amount);
    }

    public boolean withdraw(double amount) {
        if (amount > this.balance) {
            System.out.println("[ERROR] Insufficient funds!");
            return false;
        } else {
            this.balance -= amount;
            System.out.println("Withdrew: $" + amount);
            recordTransaction(-amount);
            return true;
        }

    }

    public void printTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");

        } else {
            System.out.println(buildTransactionHistory());
        }
    }

    public String buildTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            return "No transactions yet";
        } else {
            var modifedString = new StringBuilder();
            modifedString.append("--- Recent Transactions ---\n");
            int operationNumber = 1;
            for (int i = transactionHistory.size() - 1; i >= 0; i--) {
                modifedString.append(String.format("%d. $%.2f\n", operationNumber, transactionHistory.get(i)));
                operationNumber++;
            }
            return modifedString.toString();
        }
    }

    private void recordTransaction(double amount) {

        transactionHistory.add(amount);
    }

    public String getInitials() {

        if (firstName != null && lastName != null && !firstName.isEmpty() && !lastName.isEmpty()) {
            return String.format("%c.%c.", firstName.charAt(0), lastName.charAt(0));
        } else return " ";
    }


    public void deposit(double amount, String description) {
        deposit(amount);
        System.out.println("Note: " + description);
    }

    public void printDeposit() {
        System.out.println("--- Deposits Only ---");
        transactionHistory.stream()
                .filter(t -> t > 0)
                .map(t -> String.format(Locale.US, "+$%.2f", t))
                .forEach(System.out::println);

        if (transactionHistory.stream().anyMatch(t -> t < 0)) {
            System.out.println("Note: Account has withdrawal operations.");
        }
        ;

        double totalDeposited = transactionHistory.stream().filter(t -> t > 0).reduce(0.0, (a, b) -> a + b);
        System.out.println("Total Deposited: $" + totalDeposited);


    }

    public List<Double> getDeposits() {
        return transactionHistory.stream()
                .filter(t -> t > 0)
                .sorted()
                .toList();
    }

    public double calculateAnnualProfit() {
        return this.balance * (this.rate / 100) - (12 * this.monthlyFee);
    }


    public double calculateBalanceInOneYear() {
        return this.balance + calculateAnnualProfit();
    }


    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public char getAccountTier() {
        return accountTier;
    }

    public void setAccountTier(char tier) {
        this.accountTier = tier;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }
}
