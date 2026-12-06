import java.util.ArrayList;

public class BankOperations {

    private final BankSystem bank;

    public BankOperations(BankSystem bank) {
        this.bank = bank;
    }

    // Search the list for the account number
    public int linearSearch(String accountNumber) {
        ArrayList<Account> accounts = bank.getAccounts();

        for (int i = 0; i < accounts.size(); i++) {
            if (accountNumber != null && accountNumber.equals(
                    accounts.get(i).getAccountNumber())) {
                return i;
            }
        }
        return -1; // Account not found
    }

    public Account findAccount(String accountNumber) {
        int index = linearSearch(accountNumber);
        if (index == -1) {
            return null;
        }
        return bank.getAccounts().get(index);
    }

    // Remove the account if it exists
    public boolean deleteAccount(String accountNumber) {
        int index = linearSearch(accountNumber);
        if (index == -1) {
            return false;
        }
        bank.getAccounts().remove(index);
        return true;
    }

    // Add money to the account
    public boolean deposit(String accountNumber, double amount, String date) {
        Account account = findAccount(accountNumber);
        if (account == null || !isValidAmount(amount)) {
            return false;
        }
        if (!Double.isFinite(account.getCurrentBalance() + amount)) {
            return false;
        }
        return account.deposit(amount, date);
    }

    // Check the balance before withdrawing
    public boolean withdraw(String accountNumber, double amount, String date) {
        Account account = findAccount(accountNumber);
        if (account == null || !isValidAmount(amount)) {
            return false;
        }
        double balance = account.getCurrentBalance();
        if (!Double.isFinite(balance) || amount > balance) {
            return false;
        }
        return account.withdraw(amount, date);
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }
    // Custom Insertion Sort Algorithm (From Scratch)
    public void insertion_sort(Activity[] activities) {
        int n = activities.length;

        for (int i = 1; i < n; i++) {
            Activity key = activities[i];
            int j = i - 1;

            // Shift elements that are greater than key's transactionAmount to the right
            // (Change '>' to '<' if you want Descending order: largest to smallest)
            while (j >= 0 && activities[j].getTransactionAmount() > key.getTransactionAmount()) {
                activities[j + 1] = activities[j];
                j = j - 1;
            }
            activities[j + 1] = key;
        }
    }
}
