/**
 * TOPIC: Lambda Expressions & Stream API
 *
 * HOW TO RUN:
 *   javac LambdaStreamsDemo.java
 *   java LambdaStreamsDemo
 *
 * KEY CONCEPTS:
 *   - Lambda: (params) -> expression  — anonymous function
 *   - Method references: Class::method
 *   - Stream API: filter, map, reduce, collect, sorted, distinct, limit
 *   - Collectors: toList, groupingBy, joining, counting
 *   - Optional to handle null safely
 */
import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class LambdaStreamsDemo {

    // Simple record to represent a student
    record Student(String name, int age, String subject, double gpa) {}

    public static void main(String[] args) {

        // ── LAMBDA BASICS ─────────────────────────────────────────────────
        System.out.println("=== Lambda Basics ===");

        // Before lambdas (anonymous class)
        Runnable oldWay = new Runnable() {
            @Override public void run() { System.out.println("Old way: Runnable"); }
        };

        // Lambda equivalent
        Runnable newWay = () -> System.out.println("Lambda: Runnable");

        oldWay.run();
        newWay.run();

        // Lambda with parameters
        Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());
        List<String> words = new ArrayList<>(Arrays.asList("banana", "fig", "apple", "kiwi", "date"));
        words.sort(byLength);
        System.out.println("Sorted by length: " + words);

        // ── METHOD REFERENCES ─────────────────────────────────────────────
        System.out.println("\n=== Method References ===");
        List<String> names = Arrays.asList("Alice", "Bob", "Carol", "Dave");

        // Static method reference
        names.stream().map(String::toUpperCase).forEach(System.out::println);

        // ── STREAM PIPELINE ───────────────────────────────────────────────
        System.out.println("\n=== Stream: filter + map + collect ===");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> evenSquares = numbers.stream()
                .filter(n -> n % 2 == 0)          // keep even numbers
                .map(n -> n * n)                   // square them
                .collect(Collectors.toList());     // gather into list

        System.out.println("Even squares: " + evenSquares);

        // ── REDUCE ───────────────────────────────────────────────────────
        System.out.println("\n=== Stream: reduce ===");
        int sum     = numbers.stream().reduce(0, Integer::sum);
        int product = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println("Sum:     " + sum);
        System.out.println("Product: " + product);

        // ── SORTED & DISTINCT ─────────────────────────────────────────────
        System.out.println("\n=== sorted + distinct + limit ===");
        List<Integer> dupes = Arrays.asList(5, 3, 1, 3, 2, 5, 4, 2);
        List<Integer> result = dupes.stream()
                .distinct()
                .sorted()
                .limit(4)
                .collect(Collectors.toList());
        System.out.println("Distinct, sorted, limited to 4: " + result);

        // ── STUDENT STREAM OPERATIONS ─────────────────────────────────────
        System.out.println("\n=== Student Stream Operations ===");
        List<Student> students = List.of(
            new Student("Alice",  22, "Math",    3.9),
            new Student("Bob",    21, "Science", 3.2),
            new Student("Carol",  23, "Math",    3.7),
            new Student("Dave",   20, "Science", 2.8),
            new Student("Eve",    22, "Math",    3.5),
            new Student("Frank",  24, "History", 3.6)
        );

        // filter + map
        System.out.println("Math students with GPA > 3.6:");
        students.stream()
                .filter(s -> s.subject().equals("Math") && s.gpa() > 3.6)
                .map(s -> s.name() + " (GPA: " + s.gpa() + ")")
                .forEach(s -> System.out.println("  " + s));

        // sorted by GPA descending
        System.out.println("\nTop 3 by GPA:");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::gpa).reversed())
                .limit(3)
                .forEach(s -> System.out.printf("  %-8s %.1f%n", s.name(), s.gpa()));

        // Average GPA
        OptionalDouble avgGpa = students.stream()
                .mapToDouble(Student::gpa)
                .average();
        System.out.printf("%nAverage GPA: %.2f%n", avgGpa.orElse(0));

        // ── COLLECTORS ───────────────────────────────────────────────────
        System.out.println("\n=== Collectors ===");

        // groupingBy
        Map<String, List<Student>> bySubject = students.stream()
                .collect(Collectors.groupingBy(Student::subject));
        bySubject.forEach((subject, list) -> {
            System.out.println(subject + ": " + list.stream()
                    .map(Student::name).collect(Collectors.joining(", ")));
        });

        // counting per group
        System.out.println("\nCount per subject:");
        students.stream()
                .collect(Collectors.groupingBy(Student::subject, Collectors.counting()))
                .forEach((subj, count) -> System.out.println("  " + subj + " → " + count));

        // joining
        String nameList = students.stream()
                .map(Student::name)
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("\nAll names: " + nameList);

        // ── OPTIONAL ─────────────────────────────────────────────────────
        System.out.println("\n=== Optional ===");
        Optional<Student> topStudent = students.stream()
                .max(Comparator.comparingDouble(Student::gpa));

        topStudent.ifPresent(s ->
            System.out.println("Top student: " + s.name() + " with GPA " + s.gpa()));

        Optional<String> found = Optional.ofNullable(null);
        System.out.println("Null optional: " + found.orElse("No value present"));

        // ── STREAM OF PRIMITIVES ──────────────────────────────────────────
        System.out.println("\n=== IntStream ===");
        int sumTo100 = IntStream.rangeClosed(1, 100).sum();
        System.out.println("Sum 1..100 = " + sumTo100);

        IntStream.range(1, 6)
                 .map(n -> n * n)
                 .forEach(n -> System.out.print(n + " "));
        System.out.println();
    }
}
