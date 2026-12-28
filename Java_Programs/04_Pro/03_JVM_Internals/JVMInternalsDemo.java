/**
 * TOPIC: JVM Internals
 *
 * HOW TO RUN:
 *   javac JVMInternalsDemo.java
 *   java JVMInternalsDemo
 *
 * KEY CONCEPTS:
 *   - JVM Memory Model: Heap, Stack, Method Area, PC Registers
 *   - Garbage Collection: GC types, System.gc(), finalize()
 *   - String Pool (intern)
 *   - Class Loading: Bootstrap, Extension, Application classloaders
 *   - Reflection API: inspect classes at runtime
 *   - Runtime info: memory, CPU, OS
 *   - Stack overflow vs heap overflow
 *
 * NOTE: You cannot directly observe JVM internals from code,
 *       but this file demonstrates what you CAN measure and inspect.
 */
import java.lang.reflect.*;
import java.util.*;

// Sample class used for reflection demo
class Employee {
    private String name;
    private int    salary;
    public  String department;

    public Employee() { this("Unknown", 0); }

    public Employee(String name, int salary) {
        this.name       = name;
        this.salary     = salary;
        this.department = "General";
    }

    public String getName()   { return name; }
    public int    getSalary() { return salary; }

    public void promote(int raise) {
        salary += raise;
        System.out.println(name + " promoted! New salary: " + salary);
    }

    private void secretMethod() {
        System.out.println("Secret method of " + name);
    }

    @Override
    public String toString() {
        return "Employee{name=" + name + ", salary=" + salary + ", dept=" + department + "}";
    }
}

public class JVMInternalsDemo {

    public static void main(String[] args) throws Exception {

        // ── 1. JVM RUNTIME MEMORY INFO ────────────────────────────────────
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║  1. JVM Runtime Memory Info      ║");
        System.out.println("╚══════════════════════════════════╝");

        Runtime rt = Runtime.getRuntime();
        long maxMem   = rt.maxMemory()   / (1024 * 1024);
        long totalMem = rt.totalMemory() / (1024 * 1024);
        long freeMem  = rt.freeMemory()  / (1024 * 1024);
        long usedMem  = totalMem - freeMem;

        System.out.println("  Max Memory  : " + maxMem   + " MB");
        System.out.println("  Total Memory: " + totalMem + " MB");
        System.out.println("  Free Memory : " + freeMem  + " MB");
        System.out.println("  Used Memory : " + usedMem  + " MB");
        System.out.println("  CPU Cores   : " + rt.availableProcessors());

        // ── 2. SYSTEM PROPERTIES ─────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  2. JVM System Properties        ║");
        System.out.println("╚══════════════════════════════════╝");

        String[] keys = {"java.version", "java.vendor", "java.home",
                         "os.name", "os.arch", "user.name"};
        for (String key : keys) {
            System.out.printf("  %-20s : %s%n", key, System.getProperty(key));
        }

        // ── 3. STRING POOL (intern) ───────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  3. String Pool & intern()       ║");
        System.out.println("╚══════════════════════════════════╝");

        String a = "hello";                    // stored in string pool
        String b = "hello";                    // same pool reference
        String c = new String("hello");        // new heap object
        String d = c.intern();                 // pulls from pool

        System.out.println("  a == b         : " + (a == b));   // true  — same pool ref
        System.out.println("  a == c         : " + (a == c));   // false — c is new heap object
        System.out.println("  a == d         : " + (a == d));   // true  — intern returns pool ref
        System.out.println("  a.equals(c)    : " + a.equals(c)); // true  — same content

        // ── 4. GARBAGE COLLECTION ─────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  4. Garbage Collection           ║");
        System.out.println("╚══════════════════════════════════╝");

        long before = rt.freeMemory();
        List<byte[]> list = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            list.add(new byte[1024 * 10]); // allocate ~10KB each
        }
        long afterAlloc = rt.freeMemory();
        System.out.println("  Free before alloc : " + (before / 1024)      + " KB");
        System.out.println("  Free after  alloc : " + (afterAlloc / 1024)  + " KB");
        System.out.println("  Memory used       : " + ((before - afterAlloc) / 1024) + " KB");

        list = null; // make eligible for GC
        System.gc();  // hint to JVM (not guaranteed to run immediately)
        Thread.sleep(200);
        long afterGC = rt.freeMemory();
        System.out.println("  Free after GC hint: " + (afterGC / 1024) + " KB");
        System.out.println("  (GC is non-deterministic — memory may or may not be reclaimed now)");

        // ── 5. CLASS LOADING ─────────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  5. Class Loaders                ║");
        System.out.println("╚══════════════════════════════════╝");

        ClassLoader appLoader  = JVMInternalsDemo.class.getClassLoader();
        ClassLoader extLoader  = appLoader.getParent();
        ClassLoader bootLoader = extLoader != null ? extLoader.getParent() : null;

        System.out.println("  App ClassLoader    : " + appLoader);
        System.out.println("  Ext ClassLoader    : " + extLoader);
        System.out.println("  Bootstrap Loader   : " + bootLoader + " (null = native C++)");

        // Dynamic class loading
        Class<?> cls = Class.forName("java.util.ArrayList");
        System.out.println("  Dynamically loaded : " + cls.getName());
        System.out.println("  Loaded by          : " + cls.getClassLoader());

        // ── 6. REFLECTION ─────────────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  6. Reflection API               ║");
        System.out.println("╚══════════════════════════════════╝");

        Class<?> empClass = Employee.class;
        System.out.println("  Class name    : " + empClass.getName());
        System.out.println("  Simple name   : " + empClass.getSimpleName());
        System.out.println("  Superclass    : " + empClass.getSuperclass().getName());

        // Inspect fields
        System.out.println("\n  Fields:");
        for (Field f : empClass.getDeclaredFields()) {
            System.out.printf("    %-10s %-10s %s%n",
                Modifier.toString(f.getModifiers()), f.getType().getSimpleName(), f.getName());
        }

        // Inspect methods
        System.out.println("\n  Methods (declared):");
        for (Method m : empClass.getDeclaredMethods()) {
            System.out.printf("    %-10s %-10s %s%n",
                Modifier.toString(m.getModifiers()), m.getReturnType().getSimpleName(), m.getName());
        }

        // Inspect constructors
        System.out.println("\n  Constructors:");
        for (Constructor<?> con : empClass.getDeclaredConstructors()) {
            System.out.println("    " + con);
        }

        // Create instance via reflection
        System.out.println("\n  Creating instance via reflection:");
        Constructor<?> con = empClass.getDeclaredConstructor(String.class, int.class);
        Employee emp = (Employee) con.newInstance("Reflection-Alice", 75000);
        System.out.println("  Created: " + emp);

        // Invoke public method
        Method promote = empClass.getMethod("promote", int.class);
        promote.invoke(emp, 5000);

        // Access & modify private field
        Field nameField = empClass.getDeclaredField("name");
        nameField.setAccessible(true); // bypass private access
        System.out.println("  Private name via reflection: " + nameField.get(emp));
        nameField.set(emp, "Reflection-Bob"); // modify private field
        System.out.println("  Modified name: " + emp.getName());

        // Invoke private method
        Method secret = empClass.getDeclaredMethod("secretMethod");
        secret.setAccessible(true);
        secret.invoke(emp);

        // ── 7. STACK OVERFLOW EXAMPLE (conceptual) ────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  7. Stack vs Heap (conceptual)   ║");
        System.out.println("╚══════════════════════════════════╝");
        System.out.println("  Stack  — stores method calls, local vars, references");
        System.out.println("           StackOverflowError when recursion is too deep");
        System.out.println("  Heap   — stores objects created with 'new'");
        System.out.println("           OutOfMemoryError when heap is full");
        System.out.println("  Method Area — class bytecode, static vars, constants");

        try {
            infiniteRecursion(0);
        } catch (StackOverflowError e) {
            System.out.println("  Caught StackOverflowError! Stack was exhausted.");
        }
    }

    static int infiniteRecursion(int depth) {
        return infiniteRecursion(depth + 1); // no base case — overflows stack
    }
}
