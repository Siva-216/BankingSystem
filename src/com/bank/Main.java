package com.bank;

import com.bank.model.BankAccount;
import com.bank.service.BankService;

import java.util.Scanner;

public class Main {
    private static final BankService bankService = new BankService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        System.out.println("=========================================");
        System.out.println("  Welcome to the Bank Management System  ");
        System.out.println("=========================================");

        while (!exit) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        createAccount();
                        break;
                    case "2":
                        deposit();
                        break;
                    case "3":
                        withdraw();
                        break;
                    case "4":
                        checkBalance();
                        break;
                    case "5":
                        listAllAccounts();
                        break;
                    case "6":
                        exit = true;
                        System.out.println("Thank you for using the Bank Management System. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number format. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Check Balance");
        System.out.println("5. List All Accounts");
        System.out.println("6. Exit");
    }

    private static void createAccount() {
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return;
        }
        System.out.print("Enter Initial Deposit Amount: $");
        double amount = Double.parseDouble(scanner.nextLine());
        BankAccount account = bankService.createAccount(name, amount);
        System.out.println("Account created successfully!");
        System.out.println(account);
    }

    private static void deposit() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter Deposit Amount: $");
        double amount = Double.parseDouble(scanner.nextLine());
        bankService.deposit(accNum, amount);
        System.out.println("Deposit successful. New Balance: $" + String.format("%.2f", bankService.getBalance(accNum)));
    }

    private static void withdraw() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter Withdrawal Amount: $");
        double amount = Double.parseDouble(scanner.nextLine());
        bankService.withdraw(accNum, amount);
        System.out.println("Withdrawal successful. New Balance: $" + String.format("%.2f", bankService.getBalance(accNum)));
    }

    private static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        double balance = bankService.getBalance(accNum);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
    }

    private static void listAllAccounts() {
        System.out.println("\n--- All Bank Accounts ---");
        if (bankService.getAllAccounts().isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for (BankAccount acc : bankService.getAllAccounts()) {
                System.out.println(acc);
            }
        }
    }
}
