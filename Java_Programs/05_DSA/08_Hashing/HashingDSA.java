/**
 * TOPIC: Hashing — DSA Patterns
 *
 * HOW TO RUN:
 *   javac HashingDSA.java
 *   java HashingDSA
 *
 * KEY CONCEPTS:
 *   - HashMap patterns: frequency count, grouping, caching
 *   - HashSet patterns: duplicates, intersection, union
 *   - Two Sum problem
 *   - Subarray with given sum
 *   - Longest consecutive sequence
 *   - Group anagrams
 *   - First non-repeating character
 */
import java.util.*;

public class HashingDSA {

    // ── TWO SUM — O(n) ────────────────────────────────────────────────────
    // Return indices of two numbers that add up to target
    static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>(); // value → index
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    // ── FREQUENCY COUNT ───────────────────────────────────────────────────
    static Map<Character, Integer> charFrequency(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            freq.merge(c, 1, Integer::sum);
        }
        return freq;
    }

    // ── FIRST NON-REPEATING CHARACTER ─────────────────────────────────────
    static char firstNonRepeating(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) freq.merge(c, 1, Integer::sum);
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getValue() == 1) return e.getKey();
        }
        return '\0'; // all chars repeat
    }

    // ── CHECK ANAGRAM ─────────────────────────────────────────────────────
    static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) return false;
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : a.toCharArray()) freq.merge(c, 1, Integer::sum);
        for (char c : b.toCharArray()) {
            freq.merge(c, -1, Integer::sum);
            if (freq.get(c) < 0) return false;
        }
        return true;
    }

    // ── GROUP ANAGRAMS ────────────────────────────────────────────────────
    static Map<String, List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars); // sorted word is the key
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        return groups;
    }

    // ── LONGEST CONSECUTIVE SEQUENCE — O(n) ───────────────────────────────
    static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int n : nums) set.add(n);

        int longest = 0;
        for (int n : set) {
            if (!set.contains(n - 1)) { // start of a sequence
                int current = n, streak = 1;
                while (set.contains(current + 1)) { current++; streak++; }
                longest = Math.max(longest, streak);
            }
        }
        return longest;
    }

    // ── SUBARRAY WITH GIVEN SUM (prefix sum + HashMap) ────────────────────
    static int subarrayCount(int[] arr, int target) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // empty prefix
        int count = 0, sum = 0;
        for (int n : arr) {
            sum += n;
            count += prefixCount.getOrDefault(sum - target, 0);
            prefixCount.merge(sum, 1, Integer::sum);
        }
        return count;
    }

    // ── SET OPERATIONS ────────────────────────────────────────────────────
    static Set<Integer> intersection(int[] a, int[] b) {
        Set<Integer> setA = new HashSet<>(), result = new HashSet<>();
        for (int n : a) setA.add(n);
        for (int n : b) if (setA.contains(n)) result.add(n);
        return result;
    }

    static Set<Integer> union(int[] a, int[] b) {
        Set<Integer> result = new HashSet<>();
        for (int n : a) result.add(n);
        for (int n : b) result.add(n);
        return result;
    }

    public static void main(String[] args) {

        System.out.println("=== Two Sum ===");
        int[] nums = {2, 7, 11, 15};
        System.out.println("nums=" + Arrays.toString(nums) + ", target=9");
        System.out.println("Result: " + Arrays.toString(twoSum(nums, 9)));       // [0,1]
        System.out.println("Result: " + Arrays.toString(twoSum(new int[]{3,2,4}, 6))); // [1,2]

        System.out.println("\n=== Character Frequency ===");
        System.out.println(charFrequency("programming"));

        System.out.println("\n=== First Non-Repeating Character ===");
        System.out.println("'leetcode' → '" + firstNonRepeating("leetcode") + "'"); // 'l'
        System.out.println("'aabb'     → '" + firstNonRepeating("aabb") + "'");     // '\0'

        System.out.println("\n=== Anagram Check ===");
        System.out.println("listen / silent: " + isAnagram("listen", "silent")); // true
        System.out.println("hello  / world:  " + isAnagram("hello", "world"));   // false

        System.out.println("\n=== Group Anagrams ===");
        String[] words = {"eat","tea","tan","ate","nat","bat"};
        groupAnagrams(words).forEach((k, v) -> System.out.println("  " + v));

        System.out.println("\n=== Longest Consecutive Sequence ===");
        int[] a = {100, 4, 200, 1, 3, 2};
        System.out.println(Arrays.toString(a) + " → " + longestConsecutive(a)); // 4 (1,2,3,4)
        int[] b = {0,3,7,2,5,8,4,6,0,1};
        System.out.println(Arrays.toString(b) + " → " + longestConsecutive(b)); // 9

        System.out.println("\n=== Subarray Count with Target Sum ===");
        int[] arr = {1, 1, 1};
        System.out.println(Arrays.toString(arr) + ", target=2 → " + subarrayCount(arr, 2)); // 2
        int[] arr2 = {3, 4, 7, 2, -3, 1, 4, 2};
        System.out.println(Arrays.toString(arr2) + ", target=7 → " + subarrayCount(arr2, 7)); // 4

        System.out.println("\n=== Set Intersection & Union ===");
        int[] x = {1,2,3,4,5}, y = {3,4,5,6,7};
        System.out.println("Intersection: " + intersection(x, y)); // [3,4,5]
        System.out.println("Union:        " + union(x, y));        // [1..7]
    }
}
