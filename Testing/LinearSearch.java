import java.util.ArrayList;

public class LinearSearch {
    // Custom Linear Search Algorithm from scratch
    public static int linearSearch(ArrayList<Account> accounts, String accountNumber) {
        if (accountNumber == null || accounts == null) {
            return -1;
        }

        for (int i = 0; i < accounts.size(); i++) {
            if (accountNumber.equals(String.valueOf(accounts.get(i).getAccountNumber()))) {
                return i;
            }
        }
        return -1; // Account not found
    }
}


