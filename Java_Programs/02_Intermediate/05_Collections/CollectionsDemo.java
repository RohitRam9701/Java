/**
 * TOPIC: Collections Framework
 *
 * HOW TO RUN:
 *   javac CollectionsDemo.java
 *   java CollectionsDemo
 *
 * KEY CONCEPTS:
 *   - ArrayList  — ordered, allows duplicates, index-based access
 *   - LinkedList — ordered, fast insert/delete, can act as Queue/Deque
 *   - HashSet    — unordered, no duplicates
 *   - TreeSet    — sorted, no duplicates
 *   - HashMap    — key-value pairs, unordered
 *   - TreeMap    — key-value pairs, sorted by key
 *   - Collections utility class
 */
import java.util.*;

public class CollectionsDemo {

    public static void main(String[] args) {

        // ── ARRAYLIST ─────────────────────────────────────────────────────
        System.out.println("=== ArrayList ===");
        List<String> fruits = new ArrayList<>();

        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Apple");      // duplicates allowed
        fruits.add(1, "Cherry"); // insert at index 1

        System.out.println("List:    " + fruits);
        System.out.println("Size:    " + fruits.size());
        System.out.println("Get[2]:  " + fruits.get(2));
        System.out.println("Contains 'Apple': " + fruits.contains("Apple"));

        fruits.remove("Banana");     // remove by value
        fruits.remove(0);            // remove by index
        System.out.println("After removes: " + fruits);

        // Sort
        Collections.sort(fruits);
        System.out.println("Sorted: " + fruits);

        // Iterate with index
        System.out.println("Indexed iteration:");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println("  [" + i + "] " + fruits.get(i));
        }

        // ── LINKEDLIST ────────────────────────────────────────────────────
        System.out.println("\n=== LinkedList (as Queue) ===");
        LinkedList<String> queue = new LinkedList<>();

        queue.offer("Task 1"); // add to tail
        queue.offer("Task 2");
        queue.offer("Task 3");

        System.out.println("Queue: " + queue);
        System.out.println("Peek (front): " + queue.peek());  // look, don't remove
        System.out.println("Poll (dequeue): " + queue.poll()); // remove from front
        System.out.println("Queue after poll: " + queue);

        // ── HASHSET ───────────────────────────────────────────────────────
        System.out.println("\n=== HashSet ===");
        Set<String> countries = new HashSet<>();

        countries.add("India");
        countries.add("USA");
        countries.add("Japan");
        countries.add("India"); // duplicate — ignored silently

        System.out.println("Set (unordered, no duplicates): " + countries);
        System.out.println("Contains 'Japan': " + countries.contains("Japan"));
        countries.remove("USA");
        System.out.println("After removing USA: " + countries);

        // ── TREESET ───────────────────────────────────────────────────────
        System.out.println("\n=== TreeSet (sorted) ===");
        Set<Integer> numbers = new TreeSet<>();
        numbers.add(50); numbers.add(20); numbers.add(80); numbers.add(10); numbers.add(50);
        System.out.println("TreeSet: " + numbers); // automatically sorted

        // ── HASHMAP ───────────────────────────────────────────────────────
        System.out.println("\n=== HashMap ===");
        Map<String, Integer> scores = new HashMap<>();

        scores.put("Alice", 95);
        scores.put("Bob",   78);
        scores.put("Carol", 88);
        scores.put("Dave",  78);
        scores.put("Alice", 97); // overwrites existing key

        System.out.println("Map: " + scores);
        System.out.println("Alice's score: " + scores.get("Alice"));
        System.out.println("Contains 'Bob': " + scores.containsKey("Bob"));
        System.out.println("Contains score 88: " + scores.containsValue(88));

        // Iterate entries
        System.out.println("All entries:");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println("  " + entry.getKey() + " → " + entry.getValue());
        }

        // getOrDefault — safe access
        System.out.println("Eve's score: " + scores.getOrDefault("Eve", 0));

        // ── TREEMAP ───────────────────────────────────────────────────────
        System.out.println("\n=== TreeMap (sorted by key) ===");
        Map<String, Integer> sortedMap = new TreeMap<>(scores);
        System.out.println("Sorted by key: " + sortedMap);

        // ── COLLECTIONS UTILITY ───────────────────────────────────────────
        System.out.println("\n=== Collections Utility ===");
        List<Integer> nums = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6));
        System.out.println("Original: " + nums);
        System.out.println("Max: " + Collections.max(nums));
        System.out.println("Min: " + Collections.min(nums));
        Collections.sort(nums);
        System.out.println("Sorted:   " + nums);
        Collections.reverse(nums);
        System.out.println("Reversed: " + nums);
        Collections.shuffle(nums);
        System.out.println("Shuffled: " + nums);
        System.out.println("Frequency of 1: " + Collections.frequency(nums, 1));
    }
}
