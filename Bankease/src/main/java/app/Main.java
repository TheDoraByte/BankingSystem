package app;

import java.util.Scanner;
import service.BankService;
import model.Account;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();

        while (true) {
            System.out.println("\n--- WELCOME TO BANKEASE ---");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input. Enter numbers only.");
                sc.nextLine(); // clear buffer
                continue;
            }

            switch (choice) {
                case 1 -> bank.createAccount(sc);
                case 2 -> {
                    Account loggedIn = bank.login(sc);
                    if (loggedIn != null) {
                        userMenu(bank, loggedIn, sc);
                    }
                }
                case 3 -> {
                    System.out.println("Thank you for using BankEase!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    // 🔽 USER DASHBOARD AFTER LOGIN
    private static void userMenu(BankService bank, Account acc, Scanner sc) {

        while (true) {
            System.out.println("\n--- USER DASHBOARD ---");
            System.out.println("1. Credit Money");
            System.out.println("2. Debit Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");
            System.out.print("Choose option: ");

            int ch;

            try {
                ch = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input. Enter numbers only.");
                sc.nextLine();
                continue;
            }

            switch (ch) {
                case 1 -> bank.credit(acc,sc);
                case 2 -> bank.debit(acc,sc);
                case 3 -> bank.checkBalance(acc);
                case 4 -> bank.showTransactions(acc);
                case 5 -> {
                    System.out.println("Logged out successfully.");
                    return; // go back to welcome menu
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
