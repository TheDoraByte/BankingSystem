package service;
import java.util.List;

import model.Account;
import model.Transaction;
import dao.AccountDAO;
import dao.TransactionDAO;

import java.util.Scanner;

import java.util.Scanner;

public class BankService {

    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();
    private Scanner sc = new Scanner(System.in);
    public void createAccount(Scanner sc) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        sc.nextLine();


        System.out.print("Enter Email: ");
        String email = sc.nextLine();


        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Set PIN: ");
        int pin = sc.nextInt();

        Account acc = new Account(name, email, balance, pin);
        accountDAO.createAccount(acc);
    }
    public Account login(Scanner sc) {

        System.out.print("Enter Account Number: ");
        long accNo = sc.nextLong();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        Account acc = accountDAO.login(accNo, pin);

        if (acc == null) {
            System.out.println("Invalid login credentials");
        } else {
            System.out.println("Welcome " + acc.getName());
        }

        return acc;
    }

    public void credit(Account acc,Scanner sc) {

        System.out.print("Enter amount to credit: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        double newBalance = acc.getBalance() + amount;
        accountDAO.updateBalance(acc.getAccountId(), newBalance);
        acc.setBalance(newBalance);

        Transaction txn = new Transaction();
        txn.setAccountId(acc.getAccountId());
        txn.setType("CREDIT");
        txn.setAmount(amount);

        transactionDAO.addTransaction(txn);

        System.out.println("Amount credited successfully");
    }
    public void debit(Account acc,Scanner sc) {

        System.out.print("Enter amount to debit: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if (amount > acc.getBalance()) {
            System.out.println("Insufficient balance");
            return;
        }

        double newBalance = acc.getBalance() - amount;
        accountDAO.updateBalance(acc.getAccountId(), newBalance);
        acc.setBalance(newBalance);

        Transaction txn = new Transaction();
        txn.setAccountId(acc.getAccountId());
        txn.setType("DEBIT");
        txn.setAmount(amount);

        transactionDAO.addTransaction(txn);

        System.out.println("Amount debited successfully");
    }
    public void showTransactions(Account acc) {

        List<Transaction> list =
                transactionDAO.getTransactionsByAccount(acc.getAccountId());

        if (list.isEmpty()) {
            System.out.println("No transactions found");
            return;
        }

        System.out.println("\n--- TRANSACTION HISTORY ---");

        for (Transaction t : list) {
            System.out.println(
                    t.getDate() + " | " +
                            t.getType() + " | ₹" +
                            t.getAmount()
            );
        }
    }
    public void checkBalance(Account acc) {
        System.out.println("Current Balance: ₹" + acc.getBalance());
    }

}
