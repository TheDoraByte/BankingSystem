package model;

public class Account {
    private int accountId;
    private String name;
    private String email;
    private double balance;
    private int pin;
    private long accountNo;


    public Account() {}

    public Account(String name, String email, double balance, int pin) {
        this.name = name;
        this.email = email;
        this.balance = balance;
        this.pin = pin;
    }

    // Getters and Setters
    public int getAccountId() {
        return accountId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }
    public long getAccountNo() {
        return accountNo;
    }

    // ✅ SETTERS
    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }
    public void setAccountNo(long accountNo) {
        this.accountNo = accountNo;
    }

}
