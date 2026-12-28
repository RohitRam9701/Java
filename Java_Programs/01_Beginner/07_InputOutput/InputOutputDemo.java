/**
 * TOPIC: Input & Output
 *
 * HOW TO RUN:
 *   javac InputOutputDemo.java
 *   java InputOutputDemo
 *
 * KEY CONCEPTS:
 *   - System.out.println / print / printf
 *   - Scanner — reading from keyboard
 *   - Reading int, double, String, char
 *   - Input validation with hasNextInt()
 *   - Formatted output with printf and String.format
 */
import java.util.Scanner;

public class InputOutputDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ── OUTPUT ────────────────────────────────────────────────────────
        System.out.println("=== Output Methods ===");
        System.out.println("println — adds newline at end");
        System.out.print("print   — no newline ");
        System.out.print("(continues on same line)\n");
        System.out.printf("printf  — formatted: Pi = %.2f%n", Math.PI);

        // String.format
        String msg = String.format("%-10s | %5d | %.2f", "Alice", 95, 3.9);
        System.out.println(msg);

        // ── READ STRING ───────────────────────────────────────────────────
        System.out.println("\n=== Read a String ===");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name + "!");

        // ── READ INT ──────────────────────────────────────────────────────
        System.out.println("\n=== Read an Integer ===");
        System.out.print("Enter your age: ");
        while (!sc.hasNextInt()) {
            System.out.print("Not a number. Enter your age: ");
            sc.next(); // discard invalid token
        }
        int age = sc.nextInt();
        sc.nextLine(); // consume leftover newline
        System.out.println("You are " + age + " years old.");

        // ── READ DOUBLE ───────────────────────────────────────────────────
        System.out.println("\n=== Read a Double ===");
        System.out.print("Enter your GPA: ");
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid. Enter GPA: ");
            sc.next();
        }
        double gpa = sc.nextDouble();
        sc.nextLine();
        System.out.printf("GPA entered: %.2f%n", gpa);

        // ── READ CHAR ─────────────────────────────────────────────────────
        System.out.println("\n=== Read a Character ===");
        System.out.print("Enter a single character: ");
        String input = sc.nextLine();
        char ch = input.isEmpty() ? ' ' : input.charAt(0);
        System.out.println("Character: " + ch + " (ASCII: " + (int) ch + ")");

        // ── READ MULTIPLE VALUES ──────────────────────────────────────────
        System.out.println("\n=== Read Multiple Values (space separated) ===");
        System.out.print("Enter 3 numbers separated by spaces: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        sc.nextLine();
        System.out.println("Sum: " + (a + b + c) + ", Average: " + (a + b + c) / 3.0);

        // ── FORMATTED TABLE OUTPUT ────────────────────────────────────────
        System.out.println("\n=== Formatted Table ===");
        System.out.printf("%-12s %6s %8s%n", "Name", "Score", "Grade");
        System.out.println("-".repeat(28));
        Object[][] data = {
            {"Alice",  95, "A+"},
            {"Bob",    78, "B+"},
            {"Carol",  88, "A"},
        };
        for (Object[] row : data) {
            System.out.printf("%-12s %6d %8s%n", row[0], row[1], row[2]);
        }

        sc.close();
        System.out.println("\nDone!");
    }
}
