//package com.mycompany.bank;
import java.util.Scanner;

public class Bank {
    public static void main(String[] args)
    {
        //Variables
        Scanner scanner = new Scanner(System.in);
        TestBanking createAccount = new TestBanking();
        BankSystem displayAccount = new BankSystem();
        BankOperations operation = new BankOperations(displayAccount);
        errorcheck errors = new errorcheck();

        String select="";
        String account;
        String update;
        Double amount;

        while(Integer.parseInt(select) != 7)
        {
            //Interface
            System.out.print("\n\n");
            System.out.println("| ------------ BANKING SYSTEM ----------- |");
            System.out.println("| ---- 1: Create A New Account       ---- |");
            System.out.println("| ---- 2: Display Accounts           ---- |");
            System.out.println("| ---- 3: Delete Account             ---- |");
            System.out.println("| ---- 4: Update Account             ---- |");
            System.out.println("| ---- 5: Accounts Latest Activities ---- |");
            System.out.println("| ---- 6: Exit                       ---- |");
            System.out.println("| --------------------------------------- |");
            

            //Service Selection
            System.out.print("\nEnter Number Of Service: ");
            select = scanner.nextLine();
            System.out.print("\n\n");

            //Error Check
            select = errors.check_menu(select);

            //Switch
            switch (Integer.parseInt(select)) {
                case 1: 
                    createAccount.banking(displayAccount);
                    break;

                case 2:  
                    System.out.println("DISPLAYING ACCOUNTS");
                    displayAccount.displayAllAccounts();
                    break;

                case 3:   
                    System.out.println("DELETING ACCOUNT");
                    System.out.print("\nEnter Account Number: ");
                    account = scanner.nextLine();
                    account = errors.check_account(account);
                    operation.deleteAccount(account);                  
                    System.out.println("ACCOUNT DELETED!");
                    break;

                case 4:   
                    System.out.println("OPENING ACCOUNT MANAGER");
                    System.out.print("\nEnter Account Number: ");
                    account = scanner.nextLine();
                    account = errors.check_account(account);
                    
                    System.out.println("| ---- 1: Update Holder Name       ---- |");
                    System.out.println("| ---- 2: Withdraw Money           ---- |");
                    System.out.println("| ---- 3: Deposit Money            ---- |");
                    System.out.print("Choice: ");
                    update = scanner.nextLine();
                    update = errors.check_menu_update(update);

                    switch (Integer.parseInt(update)) {
                        case 1: 
                            //change name
                            break;

                        case 2:
                            amount = errors.check_amount_withdraw();
                            operation.withdraw(account, amount, account);
                            break;

                        case 3:
                            amount = errors.check_amount_deposit();
                            operation.deposit(account, amount, account);
                            break;
                    }
                    break;

                case 5: 
                    /*System.out.println("LATEST TRANSACTIONS");
                    System.out.print("\nEnter Account Number: ");
                    account = scanner.nextLine();
                    account = errors.check_account(account);
                    
                    for (Activity act : acc.getActivities()) {
                        System.out.println(act);
                    }
                    break;*/

                case 6: 
                    System.exit(0);
                    break;
            }
        }
        scanner.close();
    }
}
