import java.util.ArrayList;
import java.util.Scanner;

public class BankSystem {
    Scanner scanner = new Scanner(System.in);
    errorcheck errors = new errorcheck();
    private final ArrayList<Account> accounts = new ArrayList<>();
    printOnFile file = new printOnFile();
    // F1: Store account
    public void addAccount(Account acc) {
        accounts.add(acc);
    }
    
    // F2: Display all accounts
    public void displayAllAccounts() {
        String hold = "";
        if (accounts.isEmpty()) {
            System.out.println("| --------- NO ACCOUNTS FOUND ---------- |");
            return;
        }
        file.createFile("");

        boolean test = false;

        for (Account acc : accounts) {
            System.out.println("| - Acc No: " + acc.getAccountNumber() + " | Holder: " + acc.getAccountHolderName() + " | Opened: " + acc.getOpeningDate() + " | Balance: £" + String.format("%.2f", acc.getCurrentBalance()) + " - |");
        }

        System.out.println("\n\n| - Would you like to print all accounts and their information to a file? - |\n| - 0: YES - | - 1: NO - |\n:");
        String select = scanner.nextLine();
        select = errors.check_write(select);

        if(Integer.parseInt(select) == 0)
            {
            for (Account acc : accounts) 
                {
                    hold += "| - Acc No: " + acc.getAccountNumber() + " | Holder: " + acc.getAccountHolderName() + " | Opened: " + acc.getOpeningDate() + " | Balance: £" + String.format("%.2f", acc.getCurrentBalance()) + " - |\n";
                }
            while (test != true) {
                        switch (Integer.parseInt(select)) {
                        case 0 -> {
                            file.createFile(hold);
                            test = true;
                            break;
                        }
                        case 1 -> {
                            test = true;
                            break;
                        }
                        default -> {
                            System.out.println("Please choose 0 or 1:");
                            select = scanner.nextLine();
                        }
                    }
            }
    }
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public int countAccount() {
        int i = 100;
        if (accounts.isEmpty()) {
            return 100;
        }
        for (Account _: accounts) {
            i+=1;
        }
        return i;
    }
}


