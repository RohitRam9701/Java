/**
 * TOPIC: Operators
 *
 * HOW TO RUN:
 *   javac OperatorsDemo.java
 *   java OperatorsDemo
 *
 * KEY CONCEPTS:
 *   - Arithmetic, Relational, Logical, Assignment, Bitwise, Ternary operators
 */
public class OperatorsDemo {

    public static void main(String[] args) {

        // ── ARITHMETIC OPERATORS ─────────────────────────────────────────
        int a = 20, b = 6;
        System.out.println("=== Arithmetic ===");
        System.out.println("a + b = " + (a + b));   // 26
        System.out.println("a - b = " + (a - b));   // 14
        System.out.println("a * b = " + (a * b));   // 120
        System.out.println("a / b = " + (a / b));   // 3  (integer division)
        System.out.println("a % b = " + (a % b));   // 2  (remainder/modulo)

        // Integer division vs floating-point division
        System.out.println("20.0 / 6 = " + (20.0 / 6)); // 3.3333...

        // ── INCREMENT & DECREMENT ────────────────────────────────────────
        int count = 5;
        System.out.println("\n=== Increment / Decrement ===");
        System.out.println("count++: " + count++); // prints 5, then count becomes 6
        System.out.println("++count: " + ++count); // count becomes 7, then prints 7
        System.out.println("count--: " + count--); // prints 7, then count becomes 6
        System.out.println("--count: " + --count); // count becomes 5, then prints 5

        // ── RELATIONAL (COMPARISON) OPERATORS ───────────────────────────
        System.out.println("\n=== Relational ===");
        System.out.println("a == b : " + (a == b));  // false
        System.out.println("a != b : " + (a != b));  // true
        System.out.println("a >  b : " + (a > b));   // true
        System.out.println("a <  b : " + (a < b));   // false
        System.out.println("a >= b : " + (a >= b));  // true
        System.out.println("a <= b : " + (a <= b));  // false

        // ── LOGICAL OPERATORS ────────────────────────────────────────────
        boolean x = true, y = false;
        System.out.println("\n=== Logical ===");
        System.out.println("x && y : " + (x && y)); // AND — false
        System.out.println("x || y : " + (x || y)); // OR  — true
        System.out.println("!x     : " + (!x));      // NOT — false

        // ── ASSIGNMENT OPERATORS ─────────────────────────────────────────
        int n = 10;
        System.out.println("\n=== Assignment ===");
        n += 5;  System.out.println("n += 5  → " + n); // 15
        n -= 3;  System.out.println("n -= 3  → " + n); // 12
        n *= 2;  System.out.println("n *= 2  → " + n); // 24
        n /= 4;  System.out.println("n /= 4  → " + n); // 6
        n %= 4;  System.out.println("n %= 4  → " + n); // 2

        // ── TERNARY OPERATOR (shorthand if-else) ─────────────────────────
        int score = 75;
        String result = (score >= 60) ? "Pass" : "Fail";
        System.out.println("\n=== Ternary ===");
        System.out.println("Score " + score + " → " + result);

        // ── BITWISE OPERATORS ────────────────────────────────────────────
        int p = 5;  // binary: 0101
        int q = 3;  // binary: 0011
        System.out.println("\n=== Bitwise ===");
        System.out.println("p & q  = " + (p & q));   // AND  → 0001 = 1
        System.out.println("p | q  = " + (p | q));   // OR   → 0111 = 7
        System.out.println("p ^ q  = " + (p ^ q));   // XOR  → 0110 = 6
        System.out.println("~p     = " + (~p));       // NOT  → -6
        System.out.println("p << 1 = " + (p << 1));  // Left shift  → 10
        System.out.println("p >> 1 = " + (p >> 1));  // Right shift → 2
    }
}
