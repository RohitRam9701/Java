/**
 * TOPIC: Variables and Data Types
 *
 * HOW TO RUN:
 *   javac VariablesDemo.java
 *   java VariablesDemo
 *
 * KEY CONCEPTS:
 *   - Primitive types: byte, short, int, long, float, double, char, boolean
 *   - Reference type: String
 *   - var keyword (Java 10+) for type inference
 *   - Constants using final keyword
 */
public class VariablesDemo {

    public static void main(String[] args) {

        // ── INTEGER TYPES ────────────────────────────────────────────────
        byte  smallNum  = 100;          // -128 to 127
        short mediumNum = 30000;        // -32,768 to 32,767
        int   age       = 25;           // most commonly used integer type
        long  population = 8_000_000_000L; // L suffix required for long literals

        System.out.println("byte:  " + smallNum);
        System.out.println("short: " + mediumNum);
        System.out.println("int:   " + age);
        System.out.println("long:  " + population);

        // ── DECIMAL TYPES ────────────────────────────────────────────────
        float  pi      = 3.14f;         // f suffix required for float literals
        double precise = 3.14159265358; // more precise, default decimal type

        System.out.println("float:  " + pi);
        System.out.println("double: " + precise);

        // ── CHARACTER & BOOLEAN ──────────────────────────────────────────
        char   grade   = 'A';           // single character, use single quotes
        boolean isJavaFun = true;       // true or false only

        System.out.println("char:    " + grade);
        System.out.println("boolean: " + isJavaFun);

        // ── STRING (reference type) ──────────────────────────────────────
        String name    = "Alice";
        String greeting = "Hello, " + name + "!"; // string concatenation

        System.out.println("String:  " + greeting);

        // ── CONSTANTS (final) ────────────────────────────────────────────
        final double GRAVITY = 9.8;     // cannot be reassigned after this
        System.out.println("Gravity constant: " + GRAVITY);

        // ── TYPE INFERENCE (var) — Java 10+ ─────────────────────────────
        var score = 95;                 // compiler infers type as int
        var message = "Top scorer!";   // compiler infers type as String
        System.out.println(score + " — " + message);

        // ── TYPE CASTING ─────────────────────────────────────────────────
        int    x = 10;
        double y = x;           // implicit (widening) cast: int → double
        int    z = (int) 9.99;  // explicit (narrowing) cast: double → int (loses .99)

        System.out.println("Widening cast:  " + y);  // 10.0
        System.out.println("Narrowing cast: " + z);  // 9
    }
}
