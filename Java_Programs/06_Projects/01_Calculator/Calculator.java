/**
 * PROJECT: Console Calculator
 *
 * HOW TO RUN:
 *   javac Calculator.java
 *   java Calculator
 *
 * CONCEPTS: Scanner, switch, methods, exception handling, loops
 */
import java.util.Scanner;

public class Calculator {

    static double add(double a, double b)      { return a + b; }
    static double subtract(double a, double b) { return a - b; }
    static double multiply(double a, double b) { return a * b; }

    static double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        return a / b;
    }

    static double power(double base, double exp) {
        return Math.pow(base, exp);
    }

    static double squareRoot(double n) {
        if (n < 0) throw new ArithmeticException("Cannot take sqrt of negative number");
        return Math.sqrt(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("╔══════════════════════════╗");
        System.out.println("║    Java Calculator       ║");
        System.out.println("╚══════════════════════════╝");

        while (true) {
            System.out.println("\nOperations: + - * / ^ sqrt quit");
            System.out.print("Enter operation: ");
            String op = sc.nextLine().trim().toLowerCase();

            if (op.equals("quit") || op.equals("q")) {
                System.out.println("Goodbye!");
                break;
            }

            try {
                if (op.equals("sqrt")) {
                    System.out.print("Enter number: ");
                    double n = Double.parseDouble(sc.nextLine().trim());
                    System.out.printf("√%.2f = %.4f%n", n, squareRoot(n));
                } else {
                    System.out.print("Enter first number:  ");
                    double a = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("Enter second number: ");
                    double b = Double.parseDouble(sc.nextLine().trim());

                    double result = switch (op) {
                        case "+"  -> add(a, b);
                        case "-"  -> subtract(a, b);
                        case "*"  -> multiply(a, b);
                        case "/"  -> divide(a, b);
                        case "^"  -> power(a, b);
                        default   -> throw new IllegalArgumentException("Unknown operation: " + op);
                    };

                    System.out.printf("Result: %.2f %s %.2f = %.4f%n", a, op, b, result);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter valid numbers.");
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}
