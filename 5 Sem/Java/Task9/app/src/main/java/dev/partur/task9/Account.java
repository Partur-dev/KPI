package dev.partur.task9;

public class Account {
    private final int id;
    private int balance;

    public Account(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    // Not synchronized: the caller (Bank) holds the account's monitor.
    public int getBalance() {
        return balance;
    }

    public void withdraw(int amount) {
        if (amount > balance) {
            throw new IllegalStateException("Недостатньо коштів на рахунку " + id);
        }
        balance -= amount;
    }

    public void deposit(int amount) {
        balance += amount;
    }
}
