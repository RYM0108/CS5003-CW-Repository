//package com.mycompany.bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Account {
    private int accountNumber;
    private String accountHolderName;
    private String openingDate;
    private double currentBalance;
    private List<String> recentActivities = new ArrayList<>();

    errorcheck errors = new errorcheck();
    String accountFind;
    Scanner scanner = new Scanner(System.in);


    public Account(int accountNumber, String accountHolderName, String openingDate, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.openingDate = openingDate;
        this.currentBalance = initialBalance;
    }


    public boolean deposit(double amount, String date, int check) {
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be greater than zero.");
            return false;
        }
        currentBalance += amount;
        if (check == 1) {
            addActivity("Recieved  : £" + amount);
            System.out.println("| -------------  AMOUNT RECIEVED  ------------- |");
        } else {
            addActivity("Deposited  : £" + amount);
            System.out.println("| -------------  AMOUNT DEPOSITED  ------------ |");
        }
        return true;
    }


    public boolean withdraw(double amount, String date, int check) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be greater than zero.");
            return false;
        }
        if (amount > currentBalance) {
            System.out.println("Error: Insufficient funds. Balance cannot be negative.");
            return false;
        }
        currentBalance -= amount;
        if (check == 1) {
            addActivity("Transfered  : £" + amount);
            System.out.println("| -------------  AMOUNT TRANSFERED  ------------ |");
        } else {
            addActivity("Withdrew  : £" + amount);
            System.out.println("| -------------  AMOUNT WITHDRAWN  ------------ |");
        }
        return true;
    }


    public void addActivity(String activity) {
        recentActivities.add(activity);

        if (recentActivities.size() > 4) {
            recentActivities.remove(0);
        }
    }


    public void printActivities(BankSystem bank) {
        List<String> hold = new ArrayList<>();

        System.out.print("Enter account number: ");
        accountFind = scanner.nextLine();
        accountFind = errors.check_account(accountFind);

        for (Account account : bank.getAccounts()) { /// SEP FILE
            if (Integer.parseInt(accountFind) == account.getAccountNumber()) {
                System.out.println("| --------------------------------------------- |");
                System.out.println("| ------------- Recent Activities ------------- |");
                System.out.println("| Account: " + account.getAccountNumber() + " | Account Holder: "
                        + account.getAccountHolderName() + " |");
                System.out.println("| --------------------------------------------- |");
                int smallest;

                for (String orderActivity : account.getRecentActivities()) {
                    hold.add(orderActivity);
                }

                for (int i = 0; i < hold.size(); i++) {
                    smallest = i;
                    for (int index = i + 1; index < hold.size(); index++) {
                        if (Double.parseDouble(hold.get(index).split(":")[1].trim().replace("£", "")) < Double
                                .parseDouble(hold.get(smallest).split(":")[1].trim().replace("£", ""))) {
                            smallest = index;
                        }
                    }

                    String temporary = hold.get(i);
                    hold.set(i, hold.get(smallest));
                    hold.set(smallest, temporary);
                }

                for (String activity : hold) {
                    System.out.println("| - " + activity + " - |");
                }
                System.out.println("| --------------------------------------------- |");
                return;
            }
        }
        System.out.println("| --------------------------------------------- |");
        System.out.println("| ------------  ACCOUNT NOT FOUND  ------------ |");
        System.out.println("| --------------------------------------------- |");
    }


    public void highestMoney(BankSystem bank) {
        double compareAmount = 0;
        String user = "0";

        for (Account account : bank.getAccounts()) {
            if (compareAmount < account.getCurrentBalance()) {
                compareAmount = account.getCurrentBalance();
                user = String.valueOf(account.getAccountNumber());
            }
        }

        for (Account account : bank.getAccounts()) {
            if (Integer.parseInt(user) == account.getAccountNumber()) {
                System.out.println("| ----- WEALTHIEST ACCOUNT --- |");
                System.out.println("Number: " + account.getAccountNumber());
                System.out.println("Name: " + account.getAccountHolderName());
                System.out.println("| -------------------------- |");
            }
        }
    }


    public boolean newName(String newName) {
        accountHolderName = newName;
        return true;
    }


    public int getAccountNumber() {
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

    
    public List<String> getRecentActivities() {
        return recentActivities;
    }
}
