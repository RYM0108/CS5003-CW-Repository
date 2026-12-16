//package com.mycompany.bank;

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
            if (Integer.parseInt(accountNumber) == accounts.get(i).getAccountNumber()) {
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
            System.out.println("| --------------------------------------------- |");
            System.out.println("| ------------  ACCOUNT NOT FOUND  ------------ |");
            System.out.println("| --------------------------------------------- |");
            return false;
        }
        bank.getAccounts().remove(index);
        System.out.println("| --------------------------------------------- |");
        System.out.println("| -------------- ACCOUNT DELETED -------------- |");
        System.out.println("| --------------------------------------------- |");
        return true;
    }


    // Add money to the account
    public boolean deposit(String accountNumber, double amount, String date, int check) {
        Account account = findAccount(accountNumber);
        if (account == null || !isValidAmount(amount)) {
            return false;
        }
        if (!Double.isFinite(account.getCurrentBalance() + amount)) {
            return false;
        }
        return account.deposit(amount, date, check);
    }

    
    // Check the balance before withdrawing
    public boolean withdraw(String accountNumber, double amount, String date, int check) {
        Account account = findAccount(accountNumber);
        if (account == null || !isValidAmount(amount)) {
            System.out.print("Not enough money in account to withdraw.");
            return false;
        }
        double balance = account.getCurrentBalance();
        if (!Double.isFinite(balance) || amount > balance && check == 1) {
            System.out.print("Not enough money in account to transfer.");
            return false;
        }

        if (!Double.isFinite(balance) || amount > balance) {
            System.out.print("Not enough money in account to withdraw.");
            return false;
        }
        return account.withdraw(amount, date, check);
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    // Change Name
    public boolean newName(String accountNumber, String newName) {
        Account account = findAccount(accountNumber);
        System.out.println("| -----------  HOLDER NAME UPDATED  ----------- |");
        return account.newName(newName);
    }
}
