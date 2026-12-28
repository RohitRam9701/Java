/**
 * TOPIC: Greedy Algorithms
 *
 * HOW TO RUN:
 *   javac GreedyDSA.java
 *   java GreedyDSA
 *
 * KEY IDEA:
 *   At each step, pick the locally optimal choice.
 *   Works when local optimum leads to global optimum.
 *
 * PROBLEMS:
 *   - Activity Selection (max non-overlapping activities)
 *   - Fractional Knapsack
 *   - Minimum Coins (greedy — works only for standard coin systems)
 *   - Job Sequencing with Deadlines
 *   - Minimum Spanning Tree (Prim's concept)
 *   - Huffman Encoding idea
 */
import java.util.*;

public class GreedyDSA {

    // ── ACTIVITY SELECTION ────────────────────────────────────────────────
    // Select max number of non-overlapping activities
    // Sort by end time, greedily pick if start >= last end
    static List<int[]> activitySelection(int[][] activities) {
        // activities[i] = {start, end}
        Arrays.sort(activities, Comparator.comparingInt(a -> a[1])); // sort by end time

        List<int[]> selected = new ArrayList<>();
        int lastEnd = -1;

        for (int[] act : activities) {
            if (act[0] >= lastEnd) {
                selected.add(act);
                lastEnd = act[1];
            }
        }
        return selected;
    }

    // ── FRACTIONAL KNAPSACK ───────────────────────────────────────────────
    // Can take fractions of items — sort by value/weight ratio
    static double fractionalKnapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        Double[] ratio = new Double[n];
        for (int i = 0; i < n; i++) ratio[i] = (double) values[i] / weights[i];

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> Double.compare(ratio[b], ratio[a])); // desc by ratio

        double totalValue = 0;
        int remaining = capacity;

        for (int i : idx) {
            if (remaining <= 0) break;
            int take = Math.min(weights[i], remaining);
            totalValue += (double) take / weights[i] * values[i];
            remaining  -= take;
        }
        return totalValue;
    }

    // ── MINIMUM COINS (greedy — works for standard denominations) ─────────
    static Map<Integer, Integer> minCoins(int[] coins, int amount) {
        Arrays.sort(coins);
        Map<Integer, Integer> result = new LinkedHashMap<>();
        for (int i = coins.length - 1; i >= 0 && amount > 0; i--) {
            if (coins[i] <= amount) {
                int count = amount / coins[i];
                result.put(coins[i], count);
                amount -= coins[i] * count;
            }
        }
        return result;
    }

    // ── INTERVAL MERGING (greedy) ─────────────────────────────────────────
    // Merge all overlapping intervals
    static List<int[]> mergeIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> merged = new ArrayList<>();

        for (int[] interval : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
            } else {
                merged.get(merged.size() - 1)[1] =
                    Math.max(merged.get(merged.size() - 1)[1], interval[1]);
            }
        }
        return merged;
    }

    // ── MINIMUM PLATFORMS (train scheduling) ──────────────────────────────
    // Find minimum number of platforms to accommodate all trains
    static int minPlatforms(int[] arrival, int[] departure) {
        Arrays.sort(arrival);
        Arrays.sort(departure);

        int platforms = 1, maxPlatforms = 1;
        int i = 1, j = 0;

        while (i < arrival.length && j < departure.length) {
            if (arrival[i] <= departure[j]) { platforms++; i++; }
            else                             { platforms--; j++; }
            maxPlatforms = Math.max(maxPlatforms, platforms);
        }
        return maxPlatforms;
    }

    // ── JUMP GAME ─────────────────────────────────────────────────────────
    // Can you reach the last index? Each element = max jump length
    static boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) return false;     // can't reach index i
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return true;
    }

    public static void main(String[] args) {

        System.out.println("=== Activity Selection ===");
        int[][] activities = {{1,4},{3,5},{0,6},{5,7},{3,9},{5,9},{6,10},{8,11},{8,12},{2,14},{12,16}};
        List<int[]> selected = activitySelection(activities);
        System.out.println("Max activities: " + selected.size());
        selected.forEach(a -> System.out.println("  [" + a[0] + ", " + a[1] + "]"));

        System.out.println("\n=== Fractional Knapsack ===");
        int[] weights = {10, 20, 30};
        int[] values  = {60, 100, 120};
        System.out.printf("Max value (capacity=50): %.2f%n",
            fractionalKnapsack(weights, values, 50)); // 240.0

        System.out.println("\n=== Minimum Coins ===");
        int[] coins = {1, 5, 10, 25, 50, 100};
        System.out.println("Amount 289: " + minCoins(coins, 289));
        System.out.println("Amount 63:  " + minCoins(coins, 63));

        System.out.println("\n=== Merge Intervals ===");
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        List<int[]> merged = mergeIntervals(intervals);
        System.out.println("Merged:");
        merged.forEach(iv -> System.out.println("  [" + iv[0] + ", " + iv[1] + "]"));

        System.out.println("\n=== Minimum Platforms ===");
        int[] arrival   = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};
        System.out.println("Min platforms needed: " + minPlatforms(arrival, departure)); // 3

        System.out.println("\n=== Jump Game ===");
        System.out.println("[2,3,1,1,4] → " + canJump(new int[]{2,3,1,1,4})); // true
        System.out.println("[3,2,1,0,4] → " + canJump(new int[]{3,2,1,0,4})); // false
        System.out.println("[0]         → " + canJump(new int[]{0}));           // true
    }
}
