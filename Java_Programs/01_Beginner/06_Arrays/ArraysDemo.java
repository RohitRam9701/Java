/**
 * TOPIC: Arrays
 *
 * HOW TO RUN:
 *   javac ArraysDemo.java
 *   java ArraysDemo
 *
 * KEY CONCEPTS:
 *   - Declare, initialize, and access arrays
 *   - Array length property
 *   - 2D arrays (matrices)
 *   - java.util.Arrays utility class
 *   - Common operations: min, max, sum, average
 */
import java.util.Arrays;

public class ArraysDemo {

    public static void main(String[] args) {

        // ── DECLARE & INITIALIZE ─────────────────────────────────────────
        System.out.println("=== 1D Array ===");

        // Method 1: declare then assign
        int[] scores = new int[5];
        scores[0] = 90;
        scores[1] = 85;
        scores[2] = 78;
        scores[3] = 92;
        scores[4] = 88;

        // Method 2: inline initialization
        String[] colors = {"Red", "Green", "Blue", "Yellow"};

        // ── ACCESS & ITERATE ─────────────────────────────────────────────
        System.out.println("Scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("  scores[" + i + "] = " + scores[i]);
        }

        System.out.println("Colors (enhanced for):");
        for (String color : colors) {
            System.out.println("  " + color);
        }

        // ── COMMON OPERATIONS ────────────────────────────────────────────
        System.out.println("\n=== Array Operations ===");

        int sum = 0, max = scores[0], min = scores[0];
        for (int s : scores) {
            sum += s;
            if (s > max) max = s;
            if (s < min) min = s;
        }
        double average = (double) sum / scores.length;

        System.out.println("Sum:     " + sum);
        System.out.println("Max:     " + max);
        System.out.println("Min:     " + min);
        System.out.printf("Average: %.2f%n", average);

        // ── ARRAYS UTILITY CLASS ─────────────────────────────────────────
        System.out.println("\n=== java.util.Arrays ===");

        int[] nums = {5, 2, 8, 1, 9, 3};
        System.out.println("Before sort: " + Arrays.toString(nums));

        Arrays.sort(nums);
        System.out.println("After sort:  " + Arrays.toString(nums));

        // Binary search (array must be sorted first)
        int index = Arrays.binarySearch(nums, 8);
        System.out.println("Index of 8:  " + index);

        // Copy array
        int[] copy = Arrays.copyOf(nums, nums.length);
        System.out.println("Copy:        " + Arrays.toString(copy));

        // Fill array
        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("Filled with 7: " + Arrays.toString(filled));

        // ── 2D ARRAY (Matrix) ────────────────────────────────────────────
        System.out.println("\n=== 2D Array (3x3 Matrix) ===");

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.printf("%4d", matrix[row][col]);
            }
            System.out.println();
        }

        // ── 2D ARRAY — Matrix Addition ───────────────────────────────────
        System.out.println("\n=== Matrix Addition ===");

        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};
        int[][] result = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Result: " + Arrays.deepToString(result));
    }
}
