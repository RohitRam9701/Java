/**
 * TOPIC: Recursion & Backtracking
 *
 * HOW TO RUN:
 *   javac RecursionDSA.java
 *   java RecursionDSA
 *
 * KEY CONCEPTS:
 *   - Base case + recursive case
 *   - Call stack visualisation
 *   - Backtracking: try → recurse → undo
 *   - Classic problems: factorial, power, permutations, subsets, N-Queens
 */
import java.util.*;

public class RecursionDSA {

    // ── FACTORIAL — simple recursion ──────────────────────────────────────
    static long factorial(int n) {
        if (n <= 1) return 1;              // base case
        return n * factorial(n - 1);      // recursive case
    }

    // ── POWER (x^n) — fast exponentiation O(log n) ────────────────────────
    static double power(double x, int n) {
        if (n == 0) return 1;
        if (n < 0)  return 1.0 / power(x, -n);
        if (n % 2 == 0) {
            double half = power(x, n / 2);
            return half * half;             // avoid computing twice
        }
        return x * power(x, n - 1);
    }

    // ── SUM OF DIGITS ─────────────────────────────────────────────────────
    static int sumDigits(int n) {
        n = Math.abs(n);
        if (n < 10) return n;
        return n % 10 + sumDigits(n / 10);
    }

    // ── REVERSE A STRING recursively ──────────────────────────────────────
    static String reverse(String s) {
        if (s.length() <= 1) return s;
        return reverse(s.substring(1)) + s.charAt(0);
    }

    // ── CHECK PALINDROME recursively ──────────────────────────────────────
    static boolean isPalindrome(String s, int l, int r) {
        if (l >= r) return true;
        if (s.charAt(l) != s.charAt(r)) return false;
        return isPalindrome(s, l + 1, r - 1);
    }

    // ── ALL PERMUTATIONS of a string ──────────────────────────────────────
    static List<String> permutations(String s) {
        List<String> result = new ArrayList<>();
        permuteHelper("", s, result);
        return result;
    }

    static void permuteHelper(String prefix, String remaining, List<String> result) {
        if (remaining.isEmpty()) { result.add(prefix); return; }
        for (int i = 0; i < remaining.length(); i++) {
            permuteHelper(
                prefix + remaining.charAt(i),
                remaining.substring(0, i) + remaining.substring(i + 1),
                result
            );
        }
    }

    // ── ALL SUBSETS (Power Set) ───────────────────────────────────────────
    static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        subsetsHelper(nums, 0, new ArrayList<>(), result);
        return result;
    }

    static void subsetsHelper(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));  // add copy of current subset
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);              // choose
            subsetsHelper(nums, i + 1, current, result); // explore
            current.remove(current.size() - 1); // un-choose (backtrack)
        }
    }

    // ── N-QUEENS (backtracking) ───────────────────────────────────────────
    static List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        int[] board = new int[n]; // board[row] = column of queen in that row
        Arrays.fill(board, -1);
        nQueensHelper(board, 0, n, solutions);
        return solutions;
    }

    static void nQueensHelper(int[] board, int row, int n, List<List<String>> solutions) {
        if (row == n) {
            solutions.add(buildBoard(board, n));
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row] = col;                          // place queen
                nQueensHelper(board, row + 1, n, solutions); // recurse
                board[row] = -1;                           // remove queen (backtrack)
            }
        }
    }

    static boolean isSafe(int[] board, int row, int col) {
        for (int r = 0; r < row; r++) {
            int c = board[r];
            if (c == col || Math.abs(r - row) == Math.abs(c - col)) return false;
        }
        return true;
    }

    static List<String> buildBoard(int[] board, int n) {
        List<String> rows = new ArrayList<>();
        for (int col : board) {
            char[] row = new char[n];
            Arrays.fill(row, '.');
            row[col] = 'Q';
            rows.add(new String(row));
        }
        return rows;
    }

    public static void main(String[] args) {

        System.out.println("=== Factorial ===");
        for (int i = 0; i <= 7; i++) System.out.println(i + "! = " + factorial(i));

        System.out.println("\n=== Power (fast exponentiation) ===");
        System.out.println("2^10  = " + (long) power(2, 10));
        System.out.println("3^5   = " + (long) power(3, 5));
        System.out.println("2^-3  = " + power(2, -3));

        System.out.println("\n=== Sum of Digits ===");
        System.out.println("sumDigits(12345) = " + sumDigits(12345)); // 15
        System.out.println("sumDigits(9999)  = " + sumDigits(9999));  // 36

        System.out.println("\n=== Reverse String ===");
        System.out.println("reverse('hello') = " + reverse("hello"));

        System.out.println("\n=== Palindrome Check ===");
        String[] words = {"racecar", "hello", "madam", "java"};
        for (String w : words) {
            System.out.println("'" + w + "' palindrome: " + isPalindrome(w, 0, w.length() - 1));
        }

        System.out.println("\n=== All Permutations of 'abc' ===");
        System.out.println(permutations("abc")); // 6 permutations

        System.out.println("\n=== All Subsets of [1,2,3] ===");
        subsets(new int[]{1, 2, 3}).forEach(System.out::println); // 8 subsets

        System.out.println("\n=== N-Queens (n=4) ===");
        List<List<String>> solutions = solveNQueens(4);
        System.out.println("Total solutions: " + solutions.size()); // 2
        for (List<String> sol : solutions) {
            sol.forEach(System.out::println);
            System.out.println();
        }
    }
}
