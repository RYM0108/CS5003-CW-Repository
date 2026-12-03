import java.util.Scanner;

public class TestBanking {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankSystem bank = new BankSystem();

        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Opening Date (YYYY-MM-DD): ");
        String openDate = scanner.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = scanner.nextDouble();
        scanner.nextLine();

        Account acc = new Account(accNum, name, openDate, balance);
        bank.addAccount(acc);
        System.out.println("\nAccount created and stored successfully!\n");

        System.out.print("How many transactions do you want to enter? ");
        int count = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Transaction " + i + " ---");
            System.out.print("Enter Type (Deposit / Withdrawal): ");
            String type = scanner.nextLine();

            System.out.print("Enter Amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter Date (YYYY-MM-DD): ");
            String txDate = scanner.nextLine();

            if (type.equalsIgnoreCase("Deposit")) {
                acc.deposit(amount, txDate);
            } else if (type.equalsIgnoreCase("Withdrawal")) {
                acc.withdraw(amount, txDate);
            } else {
                System.out.println("Invalid transaction type! Skipping.");
            }
        }

        System.out.println("\n=== All Accounts in System ===");
        bank.displayAllAccounts();

        System.out.println("\n--- Last 4 Activities for " + acc.getAccountNumber() + " ---");
        for (Activity act : acc.getActivities()) {
            System.out.println(act);
        }

        scanner.close();
    }
}
