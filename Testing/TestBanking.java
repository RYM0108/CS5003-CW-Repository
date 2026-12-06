import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class TestBanking {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankSystem bank = new BankSystem();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        String openDate;
        while (true) {
            System.out.print("Enter Opening Date (DD/MM/YYYY): ");
            openDate = scanner.nextLine();
            try { LocalDate.parse(openDate, fmt); break; } 
            catch (Exception e) { System.out.println("Invalid date! Use DD/MM/YYYY."); }
        }

        double balance;
        while (true) {
            System.out.print("Enter Initial Balance: ");
            String input = scanner.nextLine();
            if (input.matches("\\d+(\\.\\d{1,2})?")) {
                balance = Double.parseDouble(input);
                break;
            }
            System.out.println("Invalid balance! Enter a positive number (e.g., 200.00).");
        }

        Account acc = new Account(accNum, name, openDate, balance);
        bank.addAccount(acc);
        System.out.println("\nAccount created and stored successfully!\n");

        System.out.print("How many transactions do you want to enter? ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Transaction " + i + " ---");
            System.out.print("Enter Type (Deposit / Withdrawal): ");
            String type = scanner.nextLine();

            double amount;
            while (true) {
                System.out.print("Enter Amount: ");
                String amtInput = scanner.nextLine();
                if (amtInput.matches("\\d+(\\.\\d{1,2})?") && Double.parseDouble(amtInput) > 0) {
                    amount = Double.parseDouble(amtInput);
                    break;
                }
                System.out.println("Invalid amount! Enter a number greater than 0.");
            }

            String txDate;
            while (true) {
                System.out.print("Enter Date (DD/MM/YYYY): ");
                txDate = scanner.nextLine();
                try { LocalDate.parse(txDate, fmt); break; } 
                catch (Exception e) { System.out.println("Invalid date! Use DD/MM/YYYY."); }
            }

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

        int size = acc.getActivities().size();
        Activity[] activityArray = new Activity[size];
        for (int i = 0; i < size; i++) {
            activityArray[i] = acc.getActivities().get(i);
        }
        
        // 2. Call your separate InsertionSort class directly (no object needed!)
        InsertionSort.insertion_sort(activityArray);
        
        System.out.println("\n--- Last 4 Activities for " + acc.getAccountNumber() + " (Sorted) ---");
        for (Activity act : activityArray) {
            System.out.println(act);
        }

        scanner.close();
    }
}
