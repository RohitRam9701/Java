/**
 * TOPIC: Unit Testing with JUnit 5
 *
 * HOW TO RUN:
 *   Option A — Maven (recommended):
 *     Add to pom.xml:
 *       <dependency>
 *           <groupId>org.junit.jupiter</groupId>
 *           <artifactId>junit-jupiter</artifactId>
 *           <version>5.10.0</version>
 *           <scope>test</scope>
 *       </dependency>
 *     Then: mvn test
 *
 *   Option B — Download JARs manually:
 *     Download from https://mvnrepository.com/artifact/org.junit.jupiter
 *       - junit-jupiter-api-5.x.x.jar
 *       - junit-jupiter-engine-5.x.x.jar
 *       - junit-platform-launcher-1.x.x.jar
 *       - opentest4j-1.x.x.jar
 *
 * KEY CONCEPTS:
 *   - @Test                 — marks a test method
 *   - @BeforeEach           — runs before each test
 *   - @AfterEach            — runs after each test
 *   - @BeforeAll            — runs once before all tests (static)
 *   - @AfterAll             — runs once after all tests (static)
 *   - @DisplayName          — custom test name
 *   - @ParameterizedTest    — run test with multiple inputs
 *   - @Disabled             — skip a test
 *   - Assertions: assertEquals, assertTrue, assertThrows, assertNull, etc.
 */
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

// ── CLASS UNDER TEST ─────────────────────────────────────────────────────────
class Calculator {

    public int add(int a, int b)      { return a + b; }
    public int subtract(int a, int b) { return a - b; }
    public int multiply(int a, int b) { return a * b; }

    public double divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        return (double) a / b;
    }

    public boolean isEven(int n)       { return n % 2 == 0; }
    public boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }

    public int factorial(int n) {
        if (n < 0)  throw new IllegalArgumentException("Negative input: " + n);
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    public String classify(int n) {
        if (n < 0)  return "Negative";
        if (n == 0) return "Zero";
        if (n < 10) return "Small";
        if (n < 100) return "Medium";
        return "Large";
    }
}

// ── TEST CLASS ────────────────────────────────────────────────────────────────
@DisplayName("Calculator Unit Tests")
public class CalculatorTest {

    private Calculator calc;

    @BeforeAll
    static void beforeAll() {
        System.out.println("=== Test Suite Starting ===");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("=== Test Suite Complete ===");
    }

    @BeforeEach
    void setUp() {
        calc = new Calculator(); // fresh instance before each test
        System.out.println("--- setUp: new Calculator created ---");
    }

    @AfterEach
    void tearDown() {
        System.out.println("--- tearDown: test done ---");
    }

    // ── ADD ───────────────────────────────────────────────────────────────
    @Test
    @DisplayName("Add two positive numbers")
    void testAddPositive() {
        assertEquals(15, calc.add(10, 5), "10 + 5 should be 15");
    }

    @Test
    @DisplayName("Add negative numbers")
    void testAddNegative() {
        assertEquals(-3, calc.add(-5, 2));
    }

    @Test
    @DisplayName("Add with zero")
    void testAddZero() {
        assertEquals(7, calc.add(7, 0));
        assertEquals(7, calc.add(0, 7));
    }

    // ── SUBTRACT ─────────────────────────────────────────────────────────
    @Test
    @DisplayName("Subtract — result is negative")
    void testSubtract() {
        assertEquals(-5, calc.subtract(5, 10));
        assertEquals(0,  calc.subtract(5, 5));
    }

    // ── MULTIPLY ─────────────────────────────────────────────────────────
    @Test
    @DisplayName("Multiply — including zero and negative")
    void testMultiply() {
        assertEquals(50,  calc.multiply(5, 10));
        assertEquals(0,   calc.multiply(5, 0));
        assertEquals(-20, calc.multiply(-4, 5));
    }

    // ── DIVIDE ────────────────────────────────────────────────────────────
    @Test
    @DisplayName("Divide — normal and decimal result")
    void testDivide() {
        assertEquals(5.0,  calc.divide(10, 2));
        assertEquals(3.33, calc.divide(10, 3), 0.01); // delta tolerance
    }

    @Test
    @DisplayName("Divide by zero throws ArithmeticException")
    void testDivideByZero() {
        ArithmeticException ex = assertThrows(
            ArithmeticException.class,
            () -> calc.divide(10, 0)
        );
        assertEquals("Cannot divide by zero", ex.getMessage());
    }

    // ── IS EVEN ───────────────────────────────────────────────────────────
    @Test
    @DisplayName("isEven — true/false checks")
    void testIsEven() {
        assertTrue(calc.isEven(4));
        assertTrue(calc.isEven(0));
        assertFalse(calc.isEven(7));
        assertFalse(calc.isEven(-3));
        assertTrue(calc.isEven(-4));
    }

    // ── IS PRIME ─────────────────────────────────────────────────────────
    @Test
    @DisplayName("isPrime — various cases")
    void testIsPrime() {
        assertTrue(calc.isPrime(2));
        assertTrue(calc.isPrime(7));
        assertTrue(calc.isPrime(97));
        assertFalse(calc.isPrime(1));
        assertFalse(calc.isPrime(0));
        assertFalse(calc.isPrime(9));
        assertFalse(calc.isPrime(-5));
    }

    // ── FACTORIAL ─────────────────────────────────────────────────────────
    @Test
    @DisplayName("Factorial — 0! = 1, n! correct")
    void testFactorial() {
        assertEquals(1,   calc.factorial(0));
        assertEquals(1,   calc.factorial(1));
        assertEquals(120, calc.factorial(5));
        assertEquals(720, calc.factorial(6));
    }

    @Test
    @DisplayName("Factorial — negative input throws exception")
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
    }

    // ── CLASSIFY ──────────────────────────────────────────────────────────
    @Test
    @DisplayName("Classify numbers")
    void testClassify() {
        assertEquals("Negative", calc.classify(-10));
        assertEquals("Zero",     calc.classify(0));
        assertEquals("Small",    calc.classify(5));
        assertEquals("Medium",   calc.classify(50));
        assertEquals("Large",    calc.classify(100));
    }

    // ── PARAMETERIZED TEST ────────────────────────────────────────────────
    @ParameterizedTest(name = "add({0}, {1}) = {2}")
    @DisplayName("Parameterized: add with multiple inputs")
    @CsvSource({
        "1,  2,  3",
        "5,  5, 10",
        "-1, 1,  0",
        "0,  0,  0",
        "100, 200, 300"
    })
    void testAddParameterized(int a, int b, int expected) {
        assertEquals(expected, calc.add(a, b));
    }

    @ParameterizedTest(name = "{0} isPrime = {1}")
    @DisplayName("Parameterized: isPrime")
    @CsvSource({
        "2, true",
        "3, true",
        "4, false",
        "13, true",
        "15, false",
        "97, true"
    })
    void testIsPrimeParameterized(int n, boolean expected) {
        assertEquals(expected, calc.isPrime(n));
    }

    // ── DISABLED TEST ─────────────────────────────────────────────────────
    @Test
    @Disabled("Feature not yet implemented")
    @DisplayName("Disabled test example")
    void testNotYetImplemented() {
        fail("This test should not run");
    }

    // ── MULTIPLE ASSERTIONS ───────────────────────────────────────────────
    @Test
    @DisplayName("assertAll — run all assertions even if some fail")
    void testAssertAll() {
        assertAll("calculator batch assertions",
            () -> assertEquals(5,  calc.add(2, 3)),
            () -> assertEquals(1,  calc.subtract(3, 2)),
            () -> assertEquals(6,  calc.multiply(2, 3)),
            () -> assertEquals(2.5, calc.divide(5, 2))
        );
    }

    // ── NULL & INSTANCE CHECKS ────────────────────────────────────────────
    @Test
    @DisplayName("assertNotNull and assertInstanceOf")
    void testNullAndInstance() {
        assertNotNull(calc);
        assertInstanceOf(Calculator.class, calc);
        String result = calc.classify(5);
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }
}
