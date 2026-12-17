package bank;


import java.util.*;

public class BankApp {

    private static final Map<Character, String> TIER_NAMES = Map.of(
            'B', "Bronze",
            'S', "Silver",
            'G', "Gold",
            'P', "Platinum"
    );

    public static void printAvailableTiers() {
        System.out.println("--- Available Account Tiers ---");
        TIER_NAMES.forEach((k, v) -> {
            System.out.println(k + " -> " + v);
        });

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double bonusThreshold = 5000.0;
        final double welcomeBonus = 250.0;
        final double minDeposit = 100.0;

        double rate;

        System.out.println("=== Java Bank: Account Opening ===");
        printAvailableTiers();

        scanner.useLocale(Locale.US);

        System.out.println("What's your first name? ");
        String firstName = scanner.next();

        System.out.println("What's your last name? ");
        String lastName = scanner.next();

        System.out.println("What's your initial deposit? ");
        double deposit = scanner.nextDouble();

        String accountType;
        char accountTier;
        double monthlyFee = 0;


        BankAccount account;

        if (deposit >= minDeposit) {


            if (deposit < 1000) {
                accountTier = 'B';
                rate = 3.0;
            } else if (deposit < 5000) {
                accountTier = 'S';
                rate = 5.0;
            } else if (deposit < 10000) {
                accountTier = 'G';
                rate = 7.5;
            } else {
                accountTier = 'P';
                rate = 10.0;
            }
            if (deposit >= bonusThreshold) {
                deposit += welcomeBonus;
                System.out.println("[BONUS APPLIED] VIP status unlocked! $" + welcomeBonus + " bonus added to your deposit.");
            }


            String accountTierName = TIER_NAMES.getOrDefault(accountTier, "Your Account Tier is not set yet. Please contact our support");

            printPlansComparison(deposit);

            Set<String> validAccountTypes = Set.of("SAVINGS", "CHECKING", "STUDENT");


            System.out.println("Choose account type (SAVINGS / CHECKING / STUDENT)");
            accountType = scanner.next().toUpperCase();
            if (!validAccountTypes.contains(accountType)) {
                System.out.println("Unknown account type. Defaulting to Checking");
                accountType = "CHECKING";
            }

            switch (accountType) {

                case "SAVINGS":
                    break;
                case "CHECKING":
                    rate = 0.0;
                    monthlyFee = 5.0;
                    break;
                case "STUDENT":
                    rate += 1.0;
                    break;
                default:
                    System.out.println("Invalid value. Please choose one from the above");
                    scanner.close();
                    return;
            }

            if (accountType.equals("SAVINGS") && accountTier == 'P') {
                account = new PremiumSavingsAccount(firstName, lastName, deposit, accountType, rate, monthlyFee, accountTier, minDeposit, 1.5);

            } else if (accountType.equals("SAVINGS")) {
                account = new SavingsAccount(firstName, lastName, deposit, accountType, rate, monthlyFee, accountTier, minDeposit);
            } else
                account = new CheckingAccount(firstName, lastName, deposit, accountType, rate, monthlyFee, accountTier);


            printAccountSummary(account, accountTierName);
            printAccountPerks(account);

        } else {
            double shortAmount = minDeposit - deposit;
            System.out.println("[ERROR] Account opening rejected. Minimum deposit is $" + minDeposit + ". "
                    + "You are $" + shortAmount + " short of the required amount.");
            scanner.close();
            return;
        }

        int action = 0;


        do {

            printMenu();
            try {
                action = scanner.nextInt();
            } catch(InputMismatchException e) {
                System.out.println("[ERROR] Invalid input! Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (action) {
                case 1:
                    System.out.println("Current Balance: $" + account.getBalance());
                    break;
                case 2:
                    System.out.println("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    System.out.println("Your current Balance is: $" + account.getBalance());
                    break;
                case 3:
                    System.out.println("Enter withdrawal amount: ");
                    double withdrawalAmount = scanner.nextDouble();
                    account.withdraw(withdrawalAmount);
                    break;
                case 4:
                    System.out.println("Enter number of years to project: ");
                    int years = scanner.nextInt();
                    calculateInvestmentProjection(account.getBalance(), account.getRate(), years);
                    break;
                case 5:
                    System.out.println("Enter requested loan amount: ");
                    double requestedLoanAmount = scanner.nextDouble();

                    System.out.println("Enter your credit score (300-850)");
                    int score = scanner.nextInt();

                    LoanApplication application = new LoanApplication(requestedLoanAmount, score);
                    if (isEligibleForLoan(account, application)) {
                        account.deposit(application.requestedAmount(), "Approved Bank Loan");
                        System.out.println("[APPROVED] Congratulations! Loan of $ " + requestedLoanAmount + " has been credited to your account.");
                        System.out.println("Your current balance: $" + account.getBalance());
                    } else {
                        System.out.println("[DECLINED] Loan application denied. Balance must be >= $2,000 and credit score >= 650");
                    }
                    break;

                case 6:
                    account.printTransactionHistory();
                    account.printDeposit();
                    System.out.println("Sorted deposits: " + account.getDeposits());
                    break;
                case 7:
                    System.out.println("Thank you for banking with us. Goodbye!");
                    break;
                default:
                    System.out.println("[ERROR] Invalid option! Please choose between 1 and 7.");
                    break;
            }

        } while (action != 7);


        scanner.close();
    }

    public static void printMenu() {
        System.out.println("--- Operations Menu ---");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Investment Projections (Compound Interest)");
        System.out.println("5. Apply for Loan");
        System.out.println("6. Recent Transactions");
        System.out.println("7. Exit");
        System.out.println("Choose an option (1-7): ");

    }

    public static void printAccountSummary(BankAccount account, String accountTierName) {
        System.out.println("--- Account Summary---");
        System.out.println("Account Holder: " + account.getFirstName() + " " + account.getLastName() + " (" + account.getInitials() + ")");
        System.out.println("Account Category: " + account.getAccountCategory());
        System.out.println("Initial Deposit: " + account.getBalance());
        System.out.println("Annual rate: " + account.getRate());
        System.out.println("Expected Annual Profit: " + account.calculateAnnualProfit());
        System.out.println("Projected Balance (1 Year): " + account.calculateBalanceInOneYear());
        System.out.println("Tier: " + accountTierName + " (" + account.getAccountTier() + ")");
        System.out.println("Account Type: " + account.getAccountType());
        System.out.println("Monthly Fee: $" + account.getMonthlyFee());

        if (account instanceof SavingsAccount savings) {
            System.out.println("Minimal Allowed Balance: $" + savings.getMinimumBalance());
        }
        if (account instanceof PremiumSavingsAccount premium) {
            System.out.println("Your cashback rate: " + premium.getCashbackRate() + "%");
        }
        if (account instanceof Taxable taxable) {
            System.out.println("Taxes to pay: $" + taxable.calculateAnnualTax());
        }
    }

    public static void calculateInvestmentProjection(double projectedBalance, double rate, int years) {
        for (int i = 0; i < years; i++) {
            double income = projectedBalance * (rate / 100);
            projectedBalance += income;
            System.out.println("Year " + (i + 1) + ": $" + projectedBalance);
        }
    }

    public static void printAccountPerks(BankAccount account) {
        if (account instanceof PremiumSavingsAccount premium) {
            System.out.println("VIP Active. Personal manager, fee free transactions and higher cashback: " + premium.getCashbackRate() + "%");
        } else if (account instanceof SavingsAccount savings) {
            System.out.println("Savings Active. Yearly % + minimum balance control: $" + savings.getMinimumBalance());
        } else {
            System.out.println("Basic Active. Base operations without any requirements");
        }
    }


    public static boolean isEligibleForLoan(BankAccount account, LoanApplication application) {
        return account.getBalance() >= 2000.0 && application.creditScore() >= 650 && application.requestedAmount() <= (account.getBalance() * 2);
    }

    public static void printPlansComparison(double deposit) {
        BankAccount[] plans = new BankAccount[]{new CheckingAccount("Demo", "Client", deposit, "CHECKING", 0.0, 5.0, 'B'), new SavingsAccount("Demo", "Client", deposit, "SAVINGS", 5.0, 0.0, 'S', 100.0), new PremiumSavingsAccount("Demo", "Client", deposit, "SAVINGS (Platinum / VIP)", 10.0, 0.0, 'P', 100.0, 1.5)};
        System.out.println("--- Annual Profit Comparison (1 Year) ---");
        for (BankAccount plan : plans) {
            System.out.println(String.format(Locale.US, "%s: $%.2f", plan.getAccountType(), plan.calculateAnnualProfit()));
        }

    }

}
