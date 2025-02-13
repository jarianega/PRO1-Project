package ex1;

public class BankAccount {
    private double balance;
    private static int id = 1001;
    private int accountId;

    public BankAccount(double balance) {
        this.balance = balance;
        accountId = id;
        id++;
    }

    /**
     * Adds amount to balance
     * Pre: amount > 0
     */
    public void deposit(double amount) {
        balance += amount;
    }

    /**
     * Withdraws amount from balance
     * Pre: amount > 0
     */
    public void withdraw(double amount) {
        balance -= amount;
    }

    /**
     * Returns the balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Returns ID of account in question
     */
    public int getId(){
        return accountId;
    }
}
