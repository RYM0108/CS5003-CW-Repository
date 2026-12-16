//package com.mycompany.bank;

import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        try ( // Variables
            Scanner scanner = new Scanner(System.in)) {
            TestBanking bankTes = new TestBanking();
            BankSystem bankSys = new BankSystem();
            BankOperations operation = new BankOperations(bankSys);
            Account acc = new Account(001, "Admin", "01/01/0001", 1000000);
            errorcheck errors = new errorcheck();
            
            String select = "0";
            String account;
            String update;
            Double amount;
            
            while (Integer.parseInt(select) != 7) {
                // Interface
                System.out.print("\n\n");
                System.out.println("| ------------- BANKING SYSTEM ------------- |");
                System.out.println("| ---- 1: Create A New Account          ---- |");
                System.out.println("| ---- 2: Display Accounts              ---- |");
                System.out.println("| ---- 3: Delete Account                ---- |");
                System.out.println("| ---- 4: Update Account                ---- |");
                System.out.println("| ---- 5: Accounts Latest Activities    ---- |");
                System.out.println("| ---- 6: Check Account With Most Money ---- |");
                System.out.println("| ---- 7: Exit                          ---- |");
                System.out.println("| ------------------------------------------ |\n");
                
                // Service Selection
                System.out.println("| ------------------------------------------ |");
                System.out.print("Enter option number(1 to 7): ");
                select = scanner.nextLine();
                System.out.print("\n\n\n\n");
                
                // Error Check
                select = errors.check_menu(select);
                
                // Switch
                switch (Integer.parseInt(select)) {
                    case 1 -> {
                        bankTes.banking(bankSys);
                        System.out.println("| ------------------------------------------ |\n");
                    }
                    
                    case 2 -> {
                        System.out.println(
                                "| ---------------------------------------- DISPLAYING ACCOUNTS ---------------------------------------- |");
                        bankSys.displayAllAccounts();
                    }
                    
                    case 3 -> {
                        System.out.println("| ------------- DELETING ACCOUNT -------------- |");
                        System.out.print("Enter account number: ");
                        account = scanner.nextLine();
                        account = errors.check_account(account);
                        operation.deleteAccount(account);
                    }
                    
                    case 4 -> {
                        System.out.println("| ---------- OPENING ACCOUNT MANAGER ---------- |");
                        System.out.print("Enter account number: ");
                        account = scanner.nextLine();
                        account = errors.check_account(account);
                        
                        int index = operation.linearSearch(account);
                        if (index == -1) {
                            System.out.println("| --------------------------------------------- |");
                            System.out.println("| ------------  ACCOUNT NOT FOUND  ------------ |");
                            System.out.println("| --------------------------------------------- |");
                        } else {
                            String newName;
                            String account2;
                            
                            System.out.println("| ---- ACCOUNT NUMBER: " + account + "         ------------ |");
                            System.out.println("| ---- 1: Update Holder Name       ------------ |");
                            System.out.println("| ---- 2: Withdraw Money           ------------ |");
                            System.out.println("| ---- 3: Deposit Money            ------------ |");
                            System.out.println("| ---- 4: Transfer Money           ------------ |");
                            System.out.println("| ---- 5: Exit                     ------------ |");
                            System.out.println("| --------------------------------------------- |");
                            
                            System.out.print("Enter option number: ");
                            update = scanner.nextLine();
                            update = errors.check_menu_update(update);
                            switch (Integer.parseInt(update)) {
                                case 1 -> {
                                    System.out.println("| - Current Account Name: " + account + " - |");
                                    System.out.println("New name: ");
                                    newName = scanner.nextLine();
                                    operation.newName(account, newName);
                                }
                                case 2 -> {
                                    amount = errors.check_amount_withdraw(0);
                                    operation.withdraw(account, amount, account, 0);
                                }
                                
                                case 3 -> {
                                    amount = errors.check_amount_deposit();
                                    operation.deposit(account, amount, account, 0);
                                }
                                
                                case 4 -> {
                                    System.out.print("Transfer to which account?: ");
                                    account2 = scanner.nextLine();
                                    account2 = errors.check_account(account2);
                                    index = operation.linearSearch(account2);
                                    if (index == -1) {
                                        System.out.println("| --------------------------------------------- |");
                                        System.out.println("| ------------  ACCOUNT NOT FOUND  ------------ |");
                                        System.out.println("| --------------------------------------------- |");
                                    } else {
                                        amount = errors.check_amount_withdraw(1);
                                        //operation.withdraw(account, amount, account, 1);
                                        if(operation.withdraw(account, amount, account, 1) == true)
                                            operation.deposit(account2, amount, account2, 1);
                                    }
                                }
                                
                                case 5 -> {
                                    break;
                                }
                            }
                        }
                    }
                    
                    case 5 -> {
                        acc.printActivities(bankSys);
                    }
                    
                    case 6 -> {
                        acc.highestMoney(bankSys);
                    }
                    
                    case 7 -> System.exit(0);
                }
            }
        }
    }
}
