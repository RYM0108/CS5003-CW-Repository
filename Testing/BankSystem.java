//package com.mycompany.bank;

import java.util.ArrayList;
import java.util.Scanner;

public class BankSystem {
    Scanner scanner = new Scanner(System.in);
    errorcheck errors = new errorcheck();
    private final ArrayList<Account> accounts = new ArrayList<>();
    printOnFile file = new printOnFile();
    int currentCount = 100;

    
    // F1: Store account
    public void addAccount(Account acc) {
        accounts.add(acc);
    }


    // F2: Display all accounts
    public void displayAllAccounts() {
        String hold = "";
        if (accounts.isEmpty()) {
            System.out.println("| --------------------------------------------- |");
            System.out.println("| ------------  ACCOUNT NOT FOUND  ------------ |");
            System.out.println("| --------------------------------------------- |");
            return;
        }

        boolean test = false;

        for (Account acc : accounts) {
            System.out.println("| - Account No: " + acc.getAccountNumber() + " | Holder: " + acc.getAccountHolderName()
                    + " | Opened: " + acc.getOpeningDate() + " | Balance: £"
                    + String.format("%.2f", acc.getCurrentBalance()) + " - |");
        }
        System.out.println(
                "| ----------------------------------------------------------------------------------------------------- |");

        System.out.println(
                "\n\n| - Would you like to print all accounts and their information to a file? - |\n| - 0: NO - | - 1: YES - |:");
        String select = scanner.nextLine();
        select = errors.check_write(select);
        System.out.println(
                "| ----------------------------------------------------------------------------------------------------- |");
        if (Integer.parseInt(select) == 1) {
            for (Account acc : accounts) {
                hold += "| - Acc No: " + acc.getAccountNumber() + " | Holder: " + acc.getAccountHolderName()
                        + " | Opened: " + acc.getOpeningDate() + " | Balance: £"
                        + String.format("%.2f", acc.getCurrentBalance()) + " - |\n";
            }
            while (test != true) {
                switch (Integer.parseInt(select)) {
                    case 1 -> {
                        file.createFile(hold);
                        test = true;
                        break;
                    }
                    case 0 -> {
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
        for (Account _ : accounts) {
            currentCount += 1;
        }
        return currentCount;
    }
}
