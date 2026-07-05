package models;

public class User {
    private String name;
    private Wallet wallet;

    public User(String name, double initialBalance) {
        this.name = name;
        this.wallet = new Wallet(initialBalance);
    }

    public String getName() {
        return name;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void rechargeWallet(double amount) {
        if (amount > 0) {
            wallet.addFunds(amount);
        }
    }
}