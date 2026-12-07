public class BankOperations {

    private final BankSystem bank;

    public BankOperations(BankSystem bank) {
        this.bank = bank;
    }

    public Account findAccount(String accountNumber) {
        int index = LinearSearch.linearSearch(bank.getAccounts(), accountNumber);
        if (index == -1) {
            return null;
        }
        return bank.getAccounts().get(index);
    }

    // Remove the account if it exists (F3)
    public boolean deleteAccount(String accountNumber) {
        int index = LinearSearch.linearSearch(bank.getAccounts(), accountNumber);
        if (index == -1) {
            return false;
        }
        bank.getAccounts().remove(index);
        return true;
    }

    // Add money to the account (F4)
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

    // Check the balance before withdrawing (F4)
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
}
