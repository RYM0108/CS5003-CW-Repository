//package com.mycompany.bank;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class TestBanking {
    public void banking(BankSystem bank) {
        try(Scanner scanner = new Scanner(System.in)) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

        int accNum = bank.countAccount();
        System.out.println("| ------- CREATING ACCOUNT NUMBER " + accNum + " ------ |");

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        String openDate;
        while (true) {
            System.out.print("Enter Opening Date (DD/MM/YYYY): ");
            openDate = scanner.nextLine();
            try {
                LocalDate.parse(openDate, fmt);
                break;
            } catch (Exception e) {
                System.out.println("Invalid date! Use DD/MM/YYYY.");
            }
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

        System.out.println("| ------- ACCOUNT CREATED AND STORED! ------ |");
        }
    }
}
