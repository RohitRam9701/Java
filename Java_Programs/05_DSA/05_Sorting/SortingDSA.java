/**
 * TOPIC: Sorting Algorithms
 *
 * HOW TO RUN:
 *   javac SortingDSA.java
 *   java SortingDSA
 *
 * ALGORITHMS: Bubble, Selection, Insertion, Merge Sort, Quick Sort
 *
 * BIG-O SUMMARY:
 *   Algorithm   | Best     | Average  | Worst    | Space
 *   Bubble      | O(n)     | O(n²)    | O(n²)    | O(1)
 *   Selection   | O(n²)    | O(n²)    | O(n²)    | O(1)
 *   Insertion   | O(n)     | O(n²)    | O(n²)    | O(1)
 *   Merge Sort  | O(n logn)| O(n logn)| O(n logn)| O(n)
 *   Quick Sort  | O(n logn)| O(n logn)| O(n²)    | O(logn)
 */
import java.util.Arrays;

public class SortingDSA {

    // ── BUBBLE SORT ───────────────────────────────────────────────────────
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j]; arr[j] = arr[j+1]; arr[j+1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break; // already sorted — early exit
        }
    }

    // ── SELECTION SORT ────────────────────────────────────────────────────
    static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int tmp = arr[minIdx]; arr[minIdx] = arr[i]; arr[i] = tmp;
        }
    }

    // ── INSERTION SORT ────────────────────────────────────────────────────
    static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i], j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // ── MERGE SORT ────────────────────────────────────────────────────────
    static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1, n2 = right - mid;
        int[] L = Arrays.copyOfRange(arr, left, mid + 1);
        int[] R = Arrays.copyOfRange(arr, mid + 1, right + 1);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // ── QUICK SORT ────────────────────────────────────────────────────────
    static void quickSort(int[] arr, int low, int high) {
        if (low >= high) return;
        int pivotIdx = partition(arr, low, high);
        quickSort(arr, low, pivotIdx - 1);
        quickSort(arr, pivotIdx + 1, high);
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high], i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
            }
        }
        int tmp = arr[i+1]; arr[i+1] = arr[high]; arr[high] = tmp;
        return i + 1;
    }

    // ── BINARY SEARCH ─────────────────────────────────────────────────────
    // O(log n) — array MUST be sorted
    static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2; // avoids integer overflow
            if      (arr[mid] == target) return mid;
            else if (arr[mid] < target)  left  = mid + 1;
            else                          right = mid - 1;
        }
        return -1; // not found
    }

    static int[] copyArr(int[] src) { return Arrays.copyOf(src, src.length); }

    public static void main(String[] args) {
        int[] original = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Original: " + Arrays.toString(original));

        int[] a = copyArr(original);
        bubbleSort(a);
        System.out.println("\nBubble Sort:    " + Arrays.toString(a));

        int[] b = copyArr(original);
        selectionSort(b);
        System.out.println("Selection Sort: " + Arrays.toString(b));

        int[] c = copyArr(original);
        insertionSort(c);
        System.out.println("Insertion Sort: " + Arrays.toString(c));

        int[] d = copyArr(original);
        mergeSort(d, 0, d.length - 1);
        System.out.println("Merge Sort:     " + Arrays.toString(d));

        int[] e = copyArr(original);
        quickSort(e, 0, e.length - 1);
        System.out.println("Quick Sort:     " + Arrays.toString(e));

        System.out.println("\n=== Binary Search ===");
        int[] sorted = {11, 12, 22, 25, 34, 64, 90};
        System.out.println("Search 25: index " + binarySearch(sorted, 25)); // 3
        System.out.println("Search 99: index " + binarySearch(sorted, 99)); // -1
    }
}
