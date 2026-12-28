/**
 * TOPIC: Dynamic Programming
 *
 * HOW TO RUN:
 *   javac DPDSA.java
 *   java DPDSA
 *
 * KEY PROBLEMS:
 *   - Fibonacci (memoization vs tabulation)
 *   - 0/1 Knapsack
 *   - Longest Common Subsequence (LCS)
 *   - Coin Change
 *   - Climbing Stairs
 */
import java.util.Arrays;

public class DPDSA {

    // ── FIBONACCI ─────────────────────────────────────────────────────────
    // Naive recursion: O(2^n) — very slow
    static long fibNaive(int n) {
        if (n <= 1) return n;
        return fibNaive(n - 1) + fibNaive(n - 2);
    }

    // Memoization (top-down): O(n) time, O(n) space
    static long fibMemo(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    // Tabulation (bottom-up): O(n) time, O(1) space
    static long fibTab(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) { long c = a + b; a = b; b = c; }
        return b;
    }

    // ── CLIMBING STAIRS ───────────────────────────────────────────────────
    // Ways to reach step n taking 1 or 2 steps at a time
    // Same recurrence as Fibonacci!  dp[i] = dp[i-1] + dp[i-2]
    static int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;
        for (int i = 3; i <= n; i++) { int c = a + b; a = b; b = c; }
        return b;
    }

    // ── COIN CHANGE: minimum coins to make amount ─────────────────────────
    // O(amount × coins.length) time and space
    static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);  // initialize with "infinity"
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) dp[i] = Math.min(dp[i], dp[i - coin] + 1);
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    // ── 0/1 KNAPSACK ──────────────────────────────────────────────────────
    // Max value using items without exceeding weight capacity
    // O(n × W) time and space
    static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i-1][w]; // don't take item i
                if (weights[i-1] <= w) {
                    dp[i][w] = Math.max(dp[i][w],
                        dp[i-1][w - weights[i-1]] + values[i-1]); // take item i
                }
            }
        }
        return dp[n][capacity];
    }

    // ── LONGEST COMMON SUBSEQUENCE (LCS) ─────────────────────────────────
    // O(m × n) time and space
    static int lcs(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i-1) == s2.charAt(j-1)) dp[i][j] = dp[i-1][j-1] + 1;
                else dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {

        System.out.println("=== Fibonacci ===");
        long[] memo = new long[50];
        Arrays.fill(memo, -1);
        System.out.println("fib(10) naive: " + fibNaive(10));
        System.out.println("fib(10) memo:  " + fibMemo(10, memo));
        System.out.println("fib(10) tab:   " + fibTab(10));
        System.out.println("fib(45) tab:   " + fibTab(45));  // 1134903170 — fast

        System.out.println("\n=== Climbing Stairs ===");
        for (int n : new int[]{1, 2, 3, 4, 5, 10}) {
            System.out.println("  stairs(" + n + ") = " + climbStairs(n));
        }

        System.out.println("\n=== Coin Change ===");
        System.out.println("coins=[1,5,6,9], amount=11: " + coinChange(new int[]{1,5,6,9}, 11)); // 2
        System.out.println("coins=[1,2,5], amount=11:   " + coinChange(new int[]{1,2,5}, 11));   // 3
        System.out.println("coins=[2], amount=3:        " + coinChange(new int[]{2}, 3));         // -1

        System.out.println("\n=== 0/1 Knapsack ===");
        int[] weights = {2, 3, 4, 5};
        int[] values  = {3, 4, 5, 6};
        int   capacity = 5;
        System.out.println("Max value (capacity=5): " + knapsack(weights, values, capacity)); // 7

        System.out.println("\n=== Longest Common Subsequence ===");
        System.out.println("LCS(ABCBDAB, BDCAB) = " + lcs("ABCBDAB", "BDCAB")); // 4 (BCAB)
        System.out.println("LCS(AGGTAB, GXTXAYB) = " + lcs("AGGTAB", "GXTXAYB")); // 4 (GTAB)
    }
}
