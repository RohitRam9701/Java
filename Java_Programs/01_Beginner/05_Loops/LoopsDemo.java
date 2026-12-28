/**
 * TOPIC: Loops — for, while, do-while, enhanced for
 *
 * HOW TO RUN:
 *   javac LoopsDemo.java
 *   java LoopsDemo
 *
 * KEY CONCEPTS:
 *   - for loop (classic and enhanced)
 *   - while loop
 *   - do-while loop
 *   - break and continue keywords
 *   - Nested loops
 */
public class LoopsDemo {

    public static void main(String[] args) {

        // ── FOR LOOP ─────────────────────────────────────────────────────
        System.out.println("=== Classic For Loop ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteration: " + i);
        }

        // ── FOR LOOP — Counting Down ──────────────────────────────────────
        System.out.println("\n=== Countdown ===");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println("\nLift off!");

        // ── WHILE LOOP ────────────────────────────────────────────────────
        System.out.println("\n=== While Loop (Guess Until Correct) ===");
        int secret = 7;
        int guess  = 1;
        while (guess != secret) {
            System.out.println("Guessing: " + guess + " — wrong, trying next...");
            guess++;
        }
        System.out.println("Found it! The secret number is: " + guess);

        // ── DO-WHILE LOOP (executes at least once) ────────────────────────
        System.out.println("\n=== Do-While Loop ===");
        int num = 1;
        do {
            System.out.println("num = " + num);
            num *= 2;
        } while (num <= 16);

        // ── ENHANCED FOR LOOP (for-each) ──────────────────────────────────
        System.out.println("\n=== Enhanced For Loop ===");
        String[] fruits = {"Apple", "Banana", "Cherry", "Mango"};
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }

        // ── BREAK ─────────────────────────────────────────────────────────
        System.out.println("\n=== Break — Stop at 5 ===");
        for (int i = 1; i <= 10; i++) {
            if (i == 6) {
                System.out.println("Reached 6, breaking out!");
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // ── CONTINUE ──────────────────────────────────────────────────────
        System.out.println("\n=== Continue — Skip Even Numbers ===");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue; // skip even numbers
            System.out.print(i + " ");
        }
        System.out.println();

        // ── NESTED LOOPS — Multiplication Table ───────────────────────────
        System.out.println("\n=== Multiplication Table (1–5) ===");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.printf("%4d", row * col); // formatted width
            }
            System.out.println();
        }

        // ── NESTED LOOPS — Star Pattern ───────────────────────────────────
        System.out.println("\n=== Star Pattern ===");
        for (int row = 1; row <= 5; row++) {
            for (int star = 1; star <= row; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
