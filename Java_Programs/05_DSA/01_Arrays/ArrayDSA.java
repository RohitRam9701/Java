/**
 * TOPIC: Arrays — DSA Patterns
 *
 * HOW TO RUN:
 *   javac ArrayDSA.java
 *   java ArrayDSA
 *
 * PATTERNS:
 *   - Two Pointers
 *   - Sliding Window
 *   - Prefix Sum
 *   - Kadane's Algorithm (max subarray)
 */
import java.util.*;

public class ArrayDSA {

    // ── TWO POINTERS: Check if array has a pair summing to target ─────────
    // O(n log n) time, O(1) space
    static boolean hasPairWithSum(int[] arr, int target) {
        Arrays.sort(arr);
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if      (sum == target) return true;
            else if (sum < target)  left++;
            else                    right--;
        }
        return false;
    }

    // ── TWO POINTERS: Reverse array in-place ──────────────────────────────
    // O(n) time, O(1) space
    static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp  = arr[left];
            arr[left] = arr[right];
            arr[right]= temp;
            left++; right--;
        }
    }

    // ── SLIDING WINDOW: Max sum of subarray of size k ─────────────────────
    // O(n) time, O(1) space
    static int maxSumSubarray(int[] arr, int k) {
        int windowSum = 0;
        for (int i = 0; i < k; i++) windowSum += arr[i];

        int maxSum = windowSum;
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k]; // slide: add new, remove old
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }

    // ── PREFIX SUM: Range sum query ───────────────────────────────────────
    // O(n) build, O(1) per query
    static int[] buildPrefixSum(int[] arr) {
        int[] prefix = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }
        return prefix;
    }

    static int rangeSum(int[] prefix, int left, int right) {
        return prefix[right + 1] - prefix[left]; // sum from index left to right (inclusive)
    }

    // ── KADANE'S: Maximum subarray sum ────────────────────────────────────
    // O(n) time, O(1) space
    static int maxSubarraySum(int[] arr) {
        int maxSoFar = arr[0], maxEndingHere = arr[0];
        for (int i = 1; i < arr.length; i++) {
            maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
            maxSoFar      = Math.max(maxSoFar, maxEndingHere);
        }
        return maxSoFar;
    }

    // ── FIND DUPLICATES using HashMap ─────────────────────────────────────
    // O(n) time, O(n) space
    static List<Integer> findDuplicates(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : arr) freq.merge(n, 1, Integer::sum);

        List<Integer> dups = new ArrayList<>();
        freq.forEach((k, v) -> { if (v > 1) dups.add(k); });
        return dups;
    }

    // ── ROTATE ARRAY by k positions ───────────────────────────────────────
    // O(n) time, O(1) space — reverse trick
    static void rotateRight(int[] arr, int k) {
        k %= arr.length;
        reverseRange(arr, 0, arr.length - 1);
        reverseRange(arr, 0, k - 1);
        reverseRange(arr, k, arr.length - 1);
    }

    static void reverseRange(int[] arr, int l, int r) {
        while (l < r) {
            int tmp = arr[l]; arr[l] = arr[r]; arr[r] = tmp;
            l++; r--;
        }
    }

    public static void main(String[] args) {

        System.out.println("=== Two Pointers: Pair Sum ===");
        int[] a = {1, 4, 7, 2, 9, 3};
        System.out.println("Has pair summing to 10: " + hasPairWithSum(a, 10)); // true (1+9)
        System.out.println("Has pair summing to 20: " + hasPairWithSum(a, 20)); // false

        System.out.println("\n=== Two Pointers: Reverse ===");
        int[] b = {1, 2, 3, 4, 5};
        reverseArray(b);
        System.out.println("Reversed: " + Arrays.toString(b));

        System.out.println("\n=== Sliding Window: Max Subarray Sum (k=3) ===");
        int[] c = {2, 1, 5, 1, 3, 2};
        System.out.println("Max sum of 3 consecutive: " + maxSumSubarray(c, 3)); // 9

        System.out.println("\n=== Prefix Sum: Range Queries ===");
        int[] d = {1, 2, 3, 4, 5, 6};
        int[] prefix = buildPrefixSum(d);
        System.out.println("Sum [1..3]: " + rangeSum(prefix, 1, 3)); // 2+3+4 = 9
        System.out.println("Sum [0..5]: " + rangeSum(prefix, 0, 5)); // 21

        System.out.println("\n=== Kadane's: Max Subarray Sum ===");
        int[] e = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Max subarray sum: " + maxSubarraySum(e)); // 6 (4,-1,2,1)

        System.out.println("\n=== Find Duplicates ===");
        int[] f = {1, 2, 3, 2, 4, 3, 5};
        System.out.println("Duplicates: " + findDuplicates(f));

        System.out.println("\n=== Rotate Right by 2 ===");
        int[] g = {1, 2, 3, 4, 5};
        rotateRight(g, 2);
        System.out.println("Rotated: " + Arrays.toString(g)); // [4, 5, 1, 2, 3]
    }
}
