/**
 * TOPIC: Generics
 *
 * HOW TO RUN:
 *   javac GenericsDemo.java
 *   java GenericsDemo
 *
 * KEY CONCEPTS:
 *   - Generic classes: <T> type parameter
 *   - Generic methods
 *   - Bounded type parameters: <T extends Number>
 *   - Wildcards: <?>, <? extends T>, <? super T>
 *   - Why generics? — type safety, no casting, reusable code
 */
import java.util.*;

// ── GENERIC CLASS: Pair<A, B> ─────────────────────────────────────────────────
class Pair<A, B> {
    private A first;
    private B second;

    public Pair(A first, B second) {
        this.first  = first;
        this.second = second;
    }

    public A getFirst()  { return first; }
    public B getSecond() { return second; }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}

// ── GENERIC CLASS: Stack<T> ───────────────────────────────────────────────────
class GenericStack<T> {

    private List<T> items = new ArrayList<>();

    public void push(T item) {
        items.add(item);
        System.out.println("Pushed: " + item);
    }

    public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        T item = items.remove(items.size() - 1);
        System.out.println("Popped: " + item);
        return item;
    }

    public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() { return items.isEmpty(); }
    public int     size()    { return items.size(); }

    @Override
    public String toString() { return "Stack" + items; }
}

// ── BOUNDED TYPE: only Number subclasses allowed ──────────────────────────────
class NumberBox<T extends Number> {

    private T value;

    public NumberBox(T value) { this.value = value; }

    public T    getValue()     { return value; }
    public double doubleValue() { return value.doubleValue(); }

    public boolean isGreaterThan(NumberBox<? extends Number> other) {
        return this.doubleValue() > other.doubleValue();
    }

    @Override
    public String toString() { return "NumberBox[" + value + "]"; }
}

// ── MAIN CLASS ────────────────────────────────────────────────────────────────
public class GenericsDemo {

    // ── GENERIC METHOD ────────────────────────────────────────────────────
    public static <T> void printArray(T[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    // Generic method with bounded type — works only with Comparable types
    public static <T extends Comparable<T>> T findMax(T[] array) {
        T max = array[0];
        for (T item : array) {
            if (item.compareTo(max) > 0) max = item;
        }
        return max;
    }

    // Wildcard: accepts List of any type — read-only
    public static void printList(List<?> list) {
        System.out.print("List: ");
        for (Object item : list) System.out.print(item + " ");
        System.out.println();
    }

    // Upper bounded wildcard: List<? extends Number> — read Number and subclasses
    public static double sumList(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) sum += n.doubleValue();
        return sum;
    }

    // Lower bounded wildcard: List<? super Integer> — write Integers into list
    public static void addNumbers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
        list.add(30);
    }

    public static void main(String[] args) {

        // ── Generic Class: Pair ───────────────────────────────────────────
        System.out.println("=== Generic Pair ===");
        Pair<String, Integer> p1 = new Pair<>("Alice", 95);
        Pair<Double, Boolean> p2 = new Pair<>(3.14, true);
        System.out.println("String-Integer pair: " + p1);
        System.out.println("Double-Boolean pair: " + p2);

        // ── Generic Class: Stack ──────────────────────────────────────────
        System.out.println("\n=== Generic Stack<String> ===");
        GenericStack<String> strStack = new GenericStack<>();
        strStack.push("Java");
        strStack.push("Python");
        strStack.push("C++");
        System.out.println("Top: " + strStack.peek());
        strStack.pop();
        System.out.println(strStack);

        System.out.println("\n=== Generic Stack<Integer> ===");
        GenericStack<Integer> intStack = new GenericStack<>();
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);
        System.out.println(intStack);

        // ── Bounded Type: NumberBox ───────────────────────────────────────
        System.out.println("\n=== Bounded Type NumberBox ===");
        NumberBox<Integer> box1 = new NumberBox<>(100);
        NumberBox<Double>  box2 = new NumberBox<>(99.5);
        System.out.println(box1 + " > " + box2 + " ? " + box1.isGreaterThan(box2));

        // ── Generic Methods ───────────────────────────────────────────────
        System.out.println("\n=== Generic Methods ===");
        Integer[] ints    = {3, 7, 1, 9, 4};
        String[]  strings = {"banana", "apple", "cherry"};
        Double[]  doubles = {1.5, 3.2, 2.8};

        System.out.print("Integer array: "); printArray(ints);
        System.out.print("String  array: "); printArray(strings);

        System.out.println("Max int:    " + findMax(ints));
        System.out.println("Max string: " + findMax(strings));
        System.out.println("Max double: " + findMax(doubles));

        // ── Wildcards ─────────────────────────────────────────────────────
        System.out.println("\n=== Wildcards ===");
        List<Integer> intList    = Arrays.asList(1, 2, 3, 4, 5);
        List<Double>  doubleList = Arrays.asList(1.1, 2.2, 3.3);
        List<String>  strList    = Arrays.asList("x", "y", "z");

        printList(intList);
        printList(strList);

        System.out.println("Sum of ints:    " + sumList(intList));
        System.out.println("Sum of doubles: " + sumList(doubleList));

        List<Number> numList = new ArrayList<>();
        addNumbers(numList);
        System.out.println("After addNumbers: " + numList);
    }
}
