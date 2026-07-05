package models;

public class Wallet {
    private double balance;

    public Wallet(double initialBalance) {
        this.balance = initialBalance;
    }

    // Add funds
    public void addFunds(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Deduct funds for booking
    public boolean deduct(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Check balance
    public double getBalance() {
        return balance;
    }

    // Check if sufficient balance
    public boolean hasSufficientBalance(double amount) {
        return balance >= amount;
    }

    // Get formatted balance with currency
    public String getFormattedBalance() {
        return String.format("Rs.%.2f", balance);
    }
    public void recharge(double amount) {
    if (amount > 0) {
        balance += amount;
    }
}
}
