/**
 * TOPIC: Exception Handling
 *
 * HOW TO RUN:
 *   javac ExceptionDemo.java
 *   java ExceptionDemo
 *
 * KEY CONCEPTS:
 *   - try / catch / finally blocks
 *   - Multiple catch blocks
 *   - throw keyword (throw an exception manually)
 *   - throws keyword (declare checked exceptions)
 *   - Custom exceptions
 *   - try-with-resources
 *   - Checked vs Unchecked exceptions
 */

// ── CUSTOM EXCEPTION ─────────────────────────────────────────────────────────
class InsufficientFundsException extends Exception {

    private double amount;

    public InsufficientFundsException(double amount) {
        super("Insufficient funds. Shortfall: $" + amount);
        this.amount = amount;
    }

    public double getAmount() { return amount; }
}

// ── CUSTOM UNCHECKED EXCEPTION ────────────────────────────────────────────────
class InvalidAgeException extends RuntimeException {

    public InvalidAgeException(String message) {
        super(message);
    }
}

// ── DEMO CLASS ───────────────────────────────────────────────────────────────
public class ExceptionDemo {

    // ── Checked exception declared with 'throws' ─────────────────────────
    static void transfer(double balance, double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(amount - balance);
        }
        System.out.println("Transfer of $" + amount + " successful!");
    }

    // ── Unchecked exception — no 'throws' needed ──────────────────────────
    static void registerUser(int age) {
        if (age < 0 || age > 130) {
            throw new InvalidAgeException("Age " + age + " is not valid.");
        }
        System.out.println("User registered with age: " + age);
    }

    // ── Method that might throw multiple exceptions ────────────────────────
    static int divide(int a, int b) {
        return a / b; // throws ArithmeticException if b == 0
    }

    static String getElement(String[] arr, int index) {
        return arr[index]; // throws ArrayIndexOutOfBoundsException
    }

    public static void main(String[] args) {

        // ── BASIC TRY-CATCH ───────────────────────────────────────────────
        System.out.println("=== Basic Try-Catch ===");
        try {
            int result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage()); // / by zero
        }

        // ── MULTIPLE CATCH BLOCKS ─────────────────────────────────────────
        System.out.println("\n=== Multiple Catch Blocks ===");
        String[] names = {"Alice", "Bob"};

        try {
            System.out.println(getElement(names, 5)); // index out of bounds
            int x = Integer.parseInt("abc");           // number format error
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Number format error: " + e.getMessage());
        }

        // ── FINALLY BLOCK ─────────────────────────────────────────────────
        System.out.println("\n=== Finally Block ===");
        try {
            System.out.println("Opening connection...");
            int result = divide(10, 2);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            // always runs — use for cleanup (close files, DB connections, etc.)
            System.out.println("Closing connection... (finally always runs)");
        }

        // ── CUSTOM CHECKED EXCEPTION ──────────────────────────────────────
        System.out.println("\n=== Custom Checked Exception ===");
        try {
            transfer(500.0, 800.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Transfer failed: " + e.getMessage());
            System.out.println("Shortfall amount: $" + e.getAmount());
        }

        try {
            transfer(1000.0, 300.0); // this should succeed
        } catch (InsufficientFundsException e) {
            System.out.println("Transfer failed: " + e.getMessage());
        }

        // ── CUSTOM UNCHECKED EXCEPTION ────────────────────────────────────
        System.out.println("\n=== Custom Unchecked Exception ===");
        try {
            registerUser(25);   // valid
            registerUser(-5);   // throws InvalidAgeException
        } catch (InvalidAgeException e) {
            System.out.println("Registration error: " + e.getMessage());
        }

        // ── MULTI-CATCH (Java 7+) ─────────────────────────────────────────
        System.out.println("\n=== Multi-Catch ===");
        try {
            String s = null;
            s.length(); // NullPointerException
        } catch (NullPointerException | IllegalArgumentException e) {
            System.out.println("Caught multi: " + e.getClass().getSimpleName());
        }

        // ── EXCEPTION HIERARCHY ───────────────────────────────────────────
        System.out.println("\n=== Exception Hierarchy Info ===");
        System.out.println("Throwable");
        System.out.println("  ├── Error        (JVM issues — don't catch these)");
        System.out.println("  └── Exception");
        System.out.println("        ├── Checked  (must handle: IOException, SQLException)");
        System.out.println("        └── RuntimeException (unchecked: NPE, IndexOutOfBounds)");
    }
}
