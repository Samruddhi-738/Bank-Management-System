
import java.util.ArrayList;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;

    private ArrayList<String> transactions;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.transactions = new ArrayList<>();

        transactions.add("Account created with balance: Rs. " + balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: Rs. " + amount);
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add("Withdrawn: Rs. " + amount);
            return true;
        }
        return false;
    }

    public ArrayList<String> getTransactions() {
        return transactions;
    }
}