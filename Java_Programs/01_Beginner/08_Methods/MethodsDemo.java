/**
 * TOPIC: Methods
 *
 * HOW TO RUN:
 *   javac MethodsDemo.java
 *   java MethodsDemo
 *
 * KEY CONCEPTS:
 *   - Method declaration: return type, name, parameters
 *   - void vs return value
 *   - Method overloading — same name, different parameters
 *   - Pass by value (primitives) vs pass by reference (objects)
 *   - Varargs (variable number of arguments)
 *   - Recursion
 *   - static vs instance methods
 */
import java.util.Arrays;

public class MethodsDemo {

    // ── VOID METHOD (no return value) ─────────────────────────────────────
    static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    // ── METHOD WITH RETURN VALUE ──────────────────────────────────────────
    static int add(int a, int b) {
        return a + b;
    }

    static double circleArea(double radius) {
        return Math.PI * radius * radius;
    }

    // ── METHOD OVERLOADING — same name, different signatures ──────────────
    static int multiply(int a, int b)             { return a * b; }
    static double multiply(double a, double b)    { return a * b; }
    static int multiply(int a, int b, int c)      { return a * b * c; }

    // ── PASS BY VALUE — primitives are COPIED ────────────────────────────
    static void tryToChange(int x) {
        x = 999; // only changes local copy
    }

    // ── PASS BY REFERENCE — objects are shared ────────────────────────────
    static void addElement(int[] arr, int index, int value) {
        arr[index] = value; // modifies the actual array
    }

    // ── VARARGS — accept any number of arguments ──────────────────────────
    static int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) total += n;
        return total;
    }

    static String joinWords(String separator, String... words) {
        return String.join(separator, words);
    }

    // ── RECURSION — method calls itself ──────────────────────────────────
    static long factorial(int n) {
        if (n == 0 || n == 1) return 1;   // base case — MUST have this
        return n * factorial(n - 1);       // recursive case
    }

    static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // ── RETURNING MULTIPLE VALUES via array ───────────────────────────────
    static int[] minMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int n : arr) {
            if (n < min) min = n;
            if (n > max) max = n;
        }
        return new int[]{min, max};
    }

    // ── HELPER METHOD — private-style (only used internally) ─────────────
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        System.out.println("=== Void Method ===");
        greet("Alice");
        greet("Bob");

        System.out.println("\n=== Return Value ===");
        System.out.println("add(5, 3) = " + add(5, 3));
        System.out.printf("circleArea(7) = %.2f%n", circleArea(7));

        System.out.println("\n=== Method Overloading ===");
        System.out.println("multiply(3, 4)       = " + multiply(3, 4));
        System.out.println("multiply(2.5, 4.0)   = " + multiply(2.5, 4.0));
        System.out.println("multiply(2, 3, 4)    = " + multiply(2, 3, 4));

        System.out.println("\n=== Pass by Value (primitives) ===");
        int num = 42;
        tryToChange(num);
        System.out.println("num after tryToChange: " + num); // still 42

        System.out.println("\n=== Pass by Reference (arrays/objects) ===");
        int[] arr = {1, 2, 3, 4, 5};
        addElement(arr, 2, 99);
        System.out.println("Array after addElement: " + Arrays.toString(arr)); // [1,2,99,4,5]

        System.out.println("\n=== Varargs ===");
        System.out.println("sum()          = " + sum());
        System.out.println("sum(1,2,3)     = " + sum(1, 2, 3));
        System.out.println("sum(1..5)      = " + sum(1, 2, 3, 4, 5));
        System.out.println("joinWords      = " + joinWords(", ", "Java", "Python", "C#"));

        System.out.println("\n=== Recursion: Factorial ===");
        for (int i = 0; i <= 7; i++) {
            System.out.println(i + "! = " + factorial(i));
        }

        System.out.println("\n=== Recursion: Fibonacci ===");
        System.out.print("Fibonacci: ");
        for (int i = 0; i < 10; i++) System.out.print(fibonacci(i) + " ");
        System.out.println();

        System.out.println("\n=== Return Multiple Values ===");
        int[] result = minMax(new int[]{5, 2, 8, 1, 9, 3});
        System.out.println("Min: " + result[0] + ", Max: " + result[1]);

        System.out.println("\n=== Helper Method: isPrime ===");
        for (int i = 1; i <= 20; i++) {
            if (isPrime(i)) System.out.print(i + " ");
        }
        System.out.println();
    }
}
