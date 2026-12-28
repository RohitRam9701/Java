/**
 * PLAYGROUND — Scratch file
 *
 * HOW TO RUN:
 *   javac Scratch.java
 *   java Scratch
 *
 * Use this file to try anything.
 * Delete and rewrite as often as you want.
 */
import java.util.*;
import java.util.stream.*;

public class Scratch {

    public static void main(String[] args) {

        // ── Try your code here ────────────────────────────────────────────

        System.out.println("Playground ready. Start experimenting!");

        // Example: quick stream test
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        int sumOfEvenSquares = nums.stream()
            .filter(n -> n % 2 == 0)
            .mapToInt(n -> n * n)
            .sum();

        System.out.println("Sum of even squares: " + sumOfEvenSquares); // 220

        // Replace everything above with whatever you're learning today
    }
}
