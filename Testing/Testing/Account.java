import java.util.LinkedList;

public class Account {
    private String accountNumber;
    private String accountHolderName;
    private String openingDate;
    private double currentBalance;
    private LinkedList<Activity> activities;

    public Account(String accountNumber, String accountHolderName, String openingDate, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.openingDate = openingDate;
        this.currentBalance = initialBalance;
        this.activities = new LinkedList<>();
    }

    public boolean deposit(double amount, String date) {
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be greater than zero.");
            return false;
        }
        currentBalance += amount;
        recordActivity(new Activity("Deposit", amount, date));
        return true;
    }

    public boolean withdraw(double amount, String date) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be greater than zero.");
            return false;
        }
        if (amount > currentBalance) {
            System.out.println("Error: Insufficient funds. Balance cannot be negative.");
            return false;
        }
        currentBalance -= amount;
        recordActivity(new Activity("Withdrawal", amount, date));
        return true;
    }

    private void recordActivity(Activity activityDetail) {
        if (activities.size() == 4) {
            activities.removeFirst();
        }
        activities.addLast(activityDetail);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getOpeningDate() {
        return openingDate;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    public LinkedList<Activity> getActivities() {
        return activities;
    }
}
