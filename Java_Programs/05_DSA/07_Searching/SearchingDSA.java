/**
 * TOPIC: Searching Algorithms
 *
 * HOW TO RUN:
 *   javac SearchingDSA.java
 *   java SearchingDSA
 *
 * ALGORITHMS:
 *   - Linear Search       O(n)
 *   - Binary Search       O(log n)  — array must be sorted
 *   - Binary Search (recursive)
 *   - Find first/last occurrence
 *   - Search in rotated sorted array
 *   - Square root using binary search
 */
import java.util.Arrays;

public class SearchingDSA {

    // ── LINEAR SEARCH — O(n) ──────────────────────────────────────────────
    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // ── BINARY SEARCH iterative — O(log n) ────────────────────────────────
    static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;  // avoids overflow
            if      (arr[mid] == target) return mid;
            else if (arr[mid] < target)  left  = mid + 1;
            else                          right = mid - 1;
        }
        return -1;
    }

    // ── BINARY SEARCH recursive — O(log n) ───────────────────────────────
    static int binarySearchRecursive(int[] arr, int target, int left, int right) {
        if (left > right) return -1;
        int mid = left + (right - left) / 2;
        if      (arr[mid] == target) return mid;
        else if (arr[mid] < target)  return binarySearchRecursive(arr, target, mid + 1, right);
        else                          return binarySearchRecursive(arr, target, left, mid - 1);
    }

    // ── FIRST OCCURRENCE in sorted array with duplicates ─────────────────
    static int firstOccurrence(int[] arr, int target) {
        int left = 0, right = arr.length - 1, result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) { result = mid; right = mid - 1; } // keep searching left
            else if (arr[mid] < target) left  = mid + 1;
            else                         right = mid - 1;
        }
        return result;
    }

    // ── LAST OCCURRENCE ───────────────────────────────────────────────────
    static int lastOccurrence(int[] arr, int target) {
        int left = 0, right = arr.length - 1, result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) { result = mid; left = mid + 1; } // keep searching right
            else if (arr[mid] < target) left  = mid + 1;
            else                         right = mid - 1;
        }
        return result;
    }

    // ── SEARCH IN ROTATED SORTED ARRAY — O(log n) ────────────────────────
    // e.g. [4,5,6,7,0,1,2] is a rotated version of [0,1,2,4,5,6,7]
    static int searchRotated(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;

            // Left half is sorted
            if (arr[left] <= arr[mid]) {
                if (target >= arr[left] && target < arr[mid]) right = mid - 1;
                else left = mid + 1;
            }
            // Right half is sorted
            else {
                if (target > arr[mid] && target <= arr[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }

    // ── FLOOR SQRT using Binary Search ────────────────────────────────────
    static int floorSqrt(int n) {
        if (n < 2) return n;
        int left = 1, right = n / 2, result = 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if ((long) mid * mid == n) return mid;
            if ((long) mid * mid < n)  { result = mid; left  = mid + 1; }
            else                          right = mid - 1;
        }
        return result;
    }

    // ── COUNT OCCURRENCES ─────────────────────────────────────────────────
    static int countOccurrences(int[] arr, int target) {
        int first = firstOccurrence(arr, target);
        if (first == -1) return 0;
        return lastOccurrence(arr, target) - first + 1;
    }

    public static void main(String[] args) {

        System.out.println("=== Linear Search ===");
        int[] unsorted = {5, 3, 8, 1, 9, 2, 7};
        System.out.println("Array:        " + Arrays.toString(unsorted));
        System.out.println("Search 9:     index " + linearSearch(unsorted, 9)); // 4
        System.out.println("Search 6:     index " + linearSearch(unsorted, 6)); // -1

        System.out.println("\n=== Binary Search (iterative) ===");
        int[] sorted = {1, 3, 5, 7, 9, 11, 13, 15};
        System.out.println("Array:        " + Arrays.toString(sorted));
        System.out.println("Search 7:     index " + binarySearch(sorted, 7));  // 3
        System.out.println("Search 10:    index " + binarySearch(sorted, 10)); // -1

        System.out.println("\n=== Binary Search (recursive) ===");
        System.out.println("Search 13:    index " + binarySearchRecursive(sorted, 13, 0, sorted.length - 1)); // 6

        System.out.println("\n=== First & Last Occurrence ===");
        int[] withDups = {1, 2, 2, 2, 3, 4, 4, 5};
        System.out.println("Array:        " + Arrays.toString(withDups));
        System.out.println("First 2:      index " + firstOccurrence(withDups, 2)); // 1
        System.out.println("Last  2:      index " + lastOccurrence(withDups, 2));  // 3
        System.out.println("Count of 2:   " + countOccurrences(withDups, 2));       // 3
        System.out.println("Count of 4:   " + countOccurrences(withDups, 4));       // 2
        System.out.println("Count of 6:   " + countOccurrences(withDups, 6));       // 0

        System.out.println("\n=== Search in Rotated Sorted Array ===");
        int[] rotated = {4, 5, 6, 7, 0, 1, 2};
        System.out.println("Array:        " + Arrays.toString(rotated));
        System.out.println("Search 0:     index " + searchRotated(rotated, 0)); // 4
        System.out.println("Search 4:     index " + searchRotated(rotated, 4)); // 0
        System.out.println("Search 3:     index " + searchRotated(rotated, 3)); // -1

        System.out.println("\n=== Floor Square Root ===");
        int[] tests = {0, 1, 4, 8, 9, 15, 16, 25, 26};
        for (int n : tests) {
            System.out.printf("  sqrt(%2d) floor = %d%n", n, floorSqrt(n));
        }
    }
}
