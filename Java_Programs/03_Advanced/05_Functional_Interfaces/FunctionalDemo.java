/**
 * TOPIC: Functional Interfaces
 *
 * HOW TO RUN:
 *   javac FunctionalDemo.java
 *   java FunctionalDemo
 *
 * KEY CONCEPTS:
 *   - @FunctionalInterface — exactly one abstract method
 *   - Built-in functional interfaces from java.util.function:
 *       Predicate<T>    — takes T, returns boolean
 *       Function<T,R>   — takes T, returns R
 *       Consumer<T>     — takes T, returns void
 *       Supplier<T>     — takes nothing, returns T
 *       BiFunction<T,U,R> — takes T and U, returns R
 *       UnaryOperator<T>  — Function where T == R
 *       BinaryOperator<T> — BiFunction where T == T == R
 *   - Composing functions with andThen(), compose(), and(), or(), negate()
 *   - Custom functional interfaces
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class FunctionalDemo {

    // ── CUSTOM FUNCTIONAL INTERFACE ───────────────────────────────────────
    @FunctionalInterface
    interface Transformer<T> {
        T transform(T input);

        // default methods are allowed
        default Transformer<T> andAlso(Transformer<T> after) {
            return input -> after.transform(this.transform(input));
        }
    }

    @FunctionalInterface
    interface TriFunction<A, B, C, R> {
        R apply(A a, B b, C c);
    }

    // ── HELPER: apply a list of predicates ────────────────────────────────
    static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        return list.stream().filter(predicate).collect(Collectors.toList());
    }

    public static void main(String[] args) {

        // ── PREDICATE<T> ─────────────────────────────────────────────────
        System.out.println("=== Predicate<T> ===");

        Predicate<Integer> isEven     = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        Predicate<String>  isLong     = s -> s.length() > 5;

        System.out.println("isEven(4):     " + isEven.test(4));
        System.out.println("isEven(7):     " + isEven.test(7));
        System.out.println("isLong(\"Hi\"):  " + isLong.test("Hi"));
        System.out.println("isLong(\"Hello World\"): " + isLong.test("Hello World"));

        // Compose predicates
        Predicate<Integer> isEvenAndPositive = isEven.and(isPositive);
        Predicate<Integer> isEvenOrNegative  = isEven.or(isPositive.negate());
        Predicate<Integer> isOdd             = isEven.negate();

        List<Integer> nums = Arrays.asList(-4, -3, -2, -1, 0, 1, 2, 3, 4);
        System.out.println("Even & Positive: " + filter(nums, isEvenAndPositive));
        System.out.println("Odd numbers:     " + filter(nums, isOdd));

        // ── FUNCTION<T,R> ─────────────────────────────────────────────────
        System.out.println("\n=== Function<T,R> ===");

        Function<String, Integer>  strToLen   = String::length;
        Function<Integer, String>  intToStr   = n -> "Number: " + n;
        Function<String, String>   toUpper    = String::toUpperCase;

        System.out.println("Length of 'Hello': " + strToLen.apply("Hello"));
        System.out.println("intToStr(42): "       + intToStr.apply(42));

        // andThen: apply first function, then apply second
        Function<String, String> lengthThenStr = strToLen.andThen(intToStr);
        System.out.println("andThen: " + lengthThenStr.apply("Java"));

        // compose: apply second function first, then first
        Function<String, String> upperThenLength =
                strToLen.andThen(intToStr).compose(toUpper);
        System.out.println("compose: " + upperThenLength.apply("java"));

        // ── CONSUMER<T> ───────────────────────────────────────────────────
        System.out.println("\n=== Consumer<T> ===");

        Consumer<String>  printUpper  = s -> System.out.println(s.toUpperCase());
        Consumer<String>  printLength = s -> System.out.println("Length: " + s.length());

        // andThen chains two consumers
        Consumer<String>  printBoth = printUpper.andThen(printLength);
        printBoth.accept("hello world");

        List<String> names = Arrays.asList("Alice", "Bob", "Carol");
        names.forEach(printUpper); // Consumer used in forEach

        // ── SUPPLIER<T> ───────────────────────────────────────────────────
        System.out.println("\n=== Supplier<T> ===");

        Supplier<String>  greeting   = () -> "Hello, Java!";
        Supplier<Double>  randomVal  = Math::random;
        Supplier<List<String>> newList = ArrayList::new;

        System.out.println("Greeting: "    + greeting.get());
        System.out.printf("Random: %.4f%n", randomVal.get());
        System.out.println("New list type: " + newList.get().getClass().getSimpleName());

        // ── BIFUNCTION<T,U,R> ─────────────────────────────────────────────
        System.out.println("\n=== BiFunction<T,U,R> ===");

        BiFunction<String, Integer, String> repeatStr = (s, n) -> s.repeat(n);
        BiFunction<Integer, Integer, Integer> add      = Integer::sum;
        BiFunction<String, String, String>   concat   = (a, b) -> a + " " + b;

        System.out.println("Repeat: " + repeatStr.apply("Java ", 3));
        System.out.println("Add:    " + add.apply(10, 20));
        System.out.println("Concat: " + concat.apply("Hello", "World"));

        // ── UNARY & BINARY OPERATOR ───────────────────────────────────────
        System.out.println("\n=== Unary & Binary Operator ===");

        UnaryOperator<Integer>  square   = n -> n * n;
        UnaryOperator<String>   trim     = String::trim;
        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        BinaryOperator<String>  longest  = (a, b) -> a.length() >= b.length() ? a : b;

        System.out.println("Square(7):   " + square.apply(7));
        System.out.println("Trim:        '" + trim.apply("  hello  ") + "'");
        System.out.println("Multiply:    " + multiply.apply(6, 7));
        System.out.println("Longest:     " + longest.apply("Java", "Python"));

        // ── CUSTOM FUNCTIONAL INTERFACE ───────────────────────────────────
        System.out.println("\n=== Custom Functional Interface ===");

        Transformer<String> addExclaim = s -> s + "!";
        Transformer<String> toUpperT   = String::toUpperCase;
        Transformer<String> combined   = addExclaim.andAlso(toUpperT);

        System.out.println("addExclaim: "  + addExclaim.transform("hello"));
        System.out.println("combined:   "  + combined.transform("hello"));

        // ── TRIFUNCTION ───────────────────────────────────────────────────
        System.out.println("\n=== TriFunction (custom) ===");
        TriFunction<String, Integer, Double, String> profile =
                (name, age, gpa) -> name + " | Age: " + age + " | GPA: " + gpa;
        System.out.println(profile.apply("Alice", 22, 3.9));

        // ── PRACTICAL: Pipeline of Functions ─────────────────────────────
        System.out.println("\n=== Function Pipeline ===");
        Function<String, String> pipeline =
                ((Function<String, String>) String::trim)
                .andThen(String::toLowerCase)
                .andThen(s -> s.replace(" ", "_"))
                .andThen(s -> s + ".txt");

        String[] inputs = {"  Hello World  ", "  My Document  ", "  Java Notes  "};
        for (String input : inputs) {
            System.out.println("'" + input + "' → '" + pipeline.apply(input) + "'");
        }
    }
}
