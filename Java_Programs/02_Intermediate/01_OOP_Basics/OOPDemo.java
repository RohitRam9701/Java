/**
 * TOPIC: OOP Basics — Classes, Objects, Constructors, Encapsulation
 *
 * HOW TO RUN:
 *   javac OOPDemo.java
 *   java OOPDemo
 *
 * KEY CONCEPTS:
 *   - Class: blueprint/template for objects
 *   - Object: instance of a class
 *   - Constructor: special method to initialize objects
 *   - Encapsulation: private fields + public getters/setters
 *   - this keyword
 *   - Static vs instance members
 */

// ── CLASS DEFINITION ─────────────────────────────────────────────────────────
class BankAccount {

    // Private fields (encapsulation — hide data from outside)
    private String owner;
    private double balance;

    // Static field — shared across all instances
    private static int totalAccounts = 0;

    // ── CONSTRUCTORS ──────────────────────────────────────────────────────
    // Default constructor
    public BankAccount() {
        this.owner   = "Unknown";
        this.balance = 0.0;
        totalAccounts++;
    }

    // Parameterized constructor
    public BankAccount(String owner, double initialBalance) {
        this.owner   = owner;
        this.balance = initialBalance;
        totalAccounts++;
    }

    // ── GETTERS & SETTERS ─────────────────────────────────────────────────
    public String getOwner()    { return owner; }
    public double getBalance()  { return balance; }

    public void setOwner(String owner) {
        if (owner != null && !owner.isEmpty()) {
            this.owner = owner;
        }
    }

    // ── METHODS ───────────────────────────────────────────────────────────
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount + " | New balance: $" + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else {
            balance -= amount;
            System.out.println("Withdrew: $" + amount + " | New balance: $" + balance);
        }
    }

    // Static method — belongs to the class, not any object
    public static int getTotalAccounts() {
        return totalAccounts;
    }

    // toString — called automatically when printing an object
    @Override
    public String toString() {
        return "BankAccount{owner='" + owner + "', balance=$" + balance + "}";
    }
}

// ── MAIN CLASS ────────────────────────────────────────────────────────────────
public class OOPDemo {

    public static void main(String[] args) {

        // Create objects (instances of BankAccount)
        BankAccount acc1 = new BankAccount("Alice", 1000.0);
        BankAccount acc2 = new BankAccount("Bob", 500.0);
        BankAccount acc3 = new BankAccount(); // default constructor

        System.out.println("=== Account Details ===");
        System.out.println(acc1);
        System.out.println(acc2);
        System.out.println(acc3);

        System.out.println("\n=== Transactions on Alice's Account ===");
        acc1.deposit(250.0);
        acc1.withdraw(100.0);
        acc1.withdraw(2000.0); // should show insufficient funds

        System.out.println("\n=== Alice's Final Balance ===");
        System.out.println("Owner:   " + acc1.getOwner());
        System.out.println("Balance: $" + acc1.getBalance());

        System.out.println("\n=== Static Field ===");
        System.out.println("Total accounts created: " + BankAccount.getTotalAccounts());

        // Encapsulation demo — you can't access acc1.balance directly
        // acc1.balance = 99999; // ← compile error: balance has private access
    }
}
