import java.util.ArrayList;

public class BankSystem {
    private final ArrayList<Account> accounts = new ArrayList<>();

    // F1: Store account
    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    // F2: Display all accounts
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for (Account acc : accounts) {
            System.out.println("Acc No: " + acc.getAccountNumber() + 
                               " | Holder: " + acc.getAccountHolderName() + 
                               " | Opened: " + acc.getOpeningDate() + 
                               " | Balance: £" + String.format("%.2f", acc.getCurrentBalance()));
        }
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }
}
