import java.util.Scanner;

public class Bank {
    public static void main(String[] args)
    {
        //Variables
        Scanner scanner = new Scanner(System.in);
        TestBanking bankTes = new TestBanking();
        BankSystem bankSys = new BankSystem();
        BankOperations operation = new BankOperations(bankSys);
        Account acc = new Account(001, "Admin", "01/01/0001", 1000000);
        errorcheck errors = new errorcheck();

        String select="0";
        String account;
        String update;
        Double amount;

        while(Integer.parseInt(select) != 7)
        {
            //Interface
            System.out.print("\n");
            System.out.println("| ------------- BANKING SYSTEM ------------- |");
            System.out.println("| ---- 1: Create A New Account          ---- |");
            System.out.println("| ---- 2: Display Accounts              ---- |");
            System.out.println("| ---- 3: Delete Account                ---- |");
            System.out.println("| ---- 4: Update Account                ---- |");
            System.out.println("| ---- 5: Accounts Latest Activities    ---- |");
            System.out.println("| ---- 6: Check Account With Most Money ---- |");
            System.out.println("| ---- 7: Exit                          ---- |");
            System.out.println("| ------------------------------------------ |\n");
            

            //Service Selection
            System.out.println("| --------------------------------------- |");
            System.out.print("Enter Service Number: ");
            select = scanner.nextLine();
            System.out.println("| --------------------------------------- |");
            System.out.print("\n\n");

            //Error Check
            select = errors.check_menu(select);

            //Switch
            switch (Integer.parseInt(select)) {
                case 1 -> {
                    bankTes.banking(bankSys);
                    }

                case 2 -> {  
                    System.out.println("| ---------------------------------------- DISPLAYING ACCOUNTS ---------------------------------------- |");
                    bankSys.displayAllAccounts();
                }

                case 3 -> {
                    //
                    System.out.println("| ---------- DELETING ACCOUNT ---------- |");
                    System.out.print("\nEnter Account Number: ");
                    account = scanner.nextLine();
                    account = errors.check_account(account);
                    operation.deleteAccount(account);
                }

                case 4 -> {   
                    System.out.println("| ---------- OPENING ACCOUNT MANAGER ---------- |");
                    System.out.print("\nEnter Account Number: ");
                    account = scanner.nextLine();
                    account = errors.check_account(account);
                    
                    int index = operation.linearSearch(account);
                    if (index == -1) 
                    {
                        System.out.println("| -------- ACCOUNT NOT FOUND ---------- |");
                    }
                    else
                    {
                        String newName;
                        String account2;

                        /* Clears Console*/
                        System.out.print("\033[H\033[2J");  
                        System.out.flush();

                        System.out.println("| ---- ACCOUNT NUMBER: " + account + "         ---- |");
                        System.out.println("| ---- 1: Update Holder Name       ---- |");
                        System.out.println("| ---- 2: Withdraw Money           ---- |");
                        System.out.println("| ---- 3: Deposit Money            ---- |");
                        System.out.println("| ---- 4: Transfer Money           ---- |");
                        System.out.println("| ---- 5: Exit                     ---- |");
                        System.out.println("| ------------------------------------- |");

                        System.out.print("Enter Option Number: ");
                        update = scanner.nextLine();
                        update = errors.check_menu_update(update);
                        switch (Integer.parseInt(update))
                        {
                            case 1 -> {
                                System.out.println("| Current Account Name: " + account + " |");
                                System.out.print("New name: ");
                                newName = scanner.nextLine();
                                operation.newName(account, newName);
                            }
                            case 2 -> {
                                amount = errors.check_amount_withdraw(0);
                                operation.withdraw(account, amount, account, 0);
                            }

                            case 3 -> {
                                amount = errors.check_amount_deposit();
                                operation.deposit(account, amount, account,0);
                            }

                            case 4 -> {
                                System.out.print("\nTransfer to which account?: ");
                                account2 = scanner.nextLine();
                                account2 = errors.check_account(account2);
                                amount = errors.check_amount_withdraw(1);
                                operation.withdraw(account, amount, account, 1);
                                operation.deposit(account2, amount, account2,1);
                            }

                            case 5 -> {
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
    scanner.close();
    }
}
