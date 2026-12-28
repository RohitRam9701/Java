/**
 * TOPIC: Strings
 *
 * HOW TO RUN:
 *   javac StringsDemo.java
 *   java StringsDemo
 *
 * KEY CONCEPTS:
 *   - String is immutable in Java
 *   - Common String methods
 *   - String comparison (== vs equals)
 *   - StringBuilder for mutable strings
 *   - String formatting
 *   - Regular expressions basics
 *   - String pool
 */
public class StringsDemo {

    public static void main(String[] args) {

        // ── STRING BASICS ─────────────────────────────────────────────────
        System.out.println("=== String Basics ===");
        String s1 = "Hello, Java!";

        System.out.println("Original:      " + s1);
        System.out.println("Length:        " + s1.length());
        System.out.println("Uppercase:     " + s1.toUpperCase());
        System.out.println("Lowercase:     " + s1.toLowerCase());
        System.out.println("Trim:          " + "  spaces  ".trim());
        System.out.println("Strip (Java11): " + "  spaces  ".strip()); // Unicode-aware

        // ── SEARCH & ACCESS ───────────────────────────────────────────────
        System.out.println("\n=== Search & Access ===");
        System.out.println("charAt(7):       " + s1.charAt(7));
        System.out.println("indexOf('J'):    " + s1.indexOf('J'));
        System.out.println("indexOf(\"Java\"): " + s1.indexOf("Java"));
        System.out.println("lastIndexOf('l'):" + s1.lastIndexOf('l'));
        System.out.println("contains(\"Java\"):" + s1.contains("Java"));
        System.out.println("startsWith(\"He\"):" + s1.startsWith("He"));
        System.out.println("endsWith(\"!\"): " + s1.endsWith("!"));

        // ── SUBSTRINGS ───────────────────────────────────────────────────
        System.out.println("\n=== Substrings ===");
        System.out.println("substring(7):    " + s1.substring(7));     // from index 7 to end
        System.out.println("substring(0,5):  " + s1.substring(0, 5));  // index 0 up to (not incl.) 5

        // ── REPLACE ──────────────────────────────────────────────────────
        System.out.println("\n=== Replace ===");
        System.out.println("replace:         " + s1.replace("Java", "World"));
        System.out.println("replaceAll:      " + "a1b2c3".replaceAll("[0-9]", "#")); // regex

        // ── SPLIT & JOIN ─────────────────────────────────────────────────
        System.out.println("\n=== Split & Join ===");
        String csv = "Alice,Bob,Carol,Dave";
        String[] parts = csv.split(",");
        for (String part : parts) {
            System.out.println("  Part: " + part);
        }
        String joined = String.join(" | ", parts);
        System.out.println("Joined: " + joined);

        // ── COMPARISON ───────────────────────────────────────────────────
        System.out.println("\n=== String Comparison ===");
        String a = "hello";
        String b = "hello";
        String c = new String("hello"); // new object in heap

        System.out.println("a == b        : " + (a == b));         // true  (same pool reference)
        System.out.println("a == c        : " + (a == c));         // false (different object)
        System.out.println("a.equals(b)   : " + a.equals(b));      // true  — ALWAYS use equals()
        System.out.println("a.equals(c)   : " + a.equals(c));      // true
        System.out.println("equalsIgnoreCase: " + a.equalsIgnoreCase("HELLO")); // true
        System.out.println("compareTo:    " + a.compareTo("world")); // negative = a comes first

        // ── STRING BUILDER (mutable, efficient concatenation) ─────────────
        System.out.println("\n=== StringBuilder ===");
        StringBuilder sb = new StringBuilder();
        sb.append("Java");
        sb.append(" is");
        sb.append(" awesome");
        sb.append("!");
        sb.insert(4, " (truly)");   // insert at position 4
        System.out.println("Built: " + sb);
        System.out.println("Reversed: " + sb.reverse());
        sb.reverse(); // revert
        sb.delete(4, 12);           // delete from index 4 to 12
        System.out.println("After delete: " + sb);

        // Performance comparison
        System.out.println("\n--- Concatenation performance tip ---");
        System.out.println("Use StringBuilder in loops, not String += in loops!");

        // ── STRING FORMATTING ─────────────────────────────────────────────
        System.out.println("\n=== String Formatting ===");
        String formatted = String.format("Name: %-10s | Age: %3d | Score: %.2f", "Alice", 22, 98.567);
        System.out.println(formatted);

        // Formatted (Java 15+)
        String name = "Bob";
        int age = 30;
        String msg = "Hello, %s! You are %d years old.".formatted(name, age);
        System.out.println(msg);

        // printf
        System.out.printf("Pi = %.5f%n", Math.PI);

        // ── CHAR OPERATIONS ───────────────────────────────────────────────
        System.out.println("\n=== Char Operations ===");
        String text = "Hello World 123";
        long letters = text.chars().filter(Character::isLetter).count();
        long digits  = text.chars().filter(Character::isDigit).count();
        long spaces  = text.chars().filter(ch -> ch == ' ').count();
        System.out.println("Letters: " + letters + ", Digits: " + digits + ", Spaces: " + spaces);

        // ── isBlank / isEmpty ─────────────────────────────────────────────
        System.out.println("\n=== Blank / Empty Checks ===");
        System.out.println("\"\"   isEmpty:  " + "".isEmpty());
        System.out.println("\"\"   isBlank:  " + "".isBlank());
        System.out.println("\"   \" isBlank: " + "   ".isBlank());   // true — only whitespace
        System.out.println("\"hi\"  isBlank: " + "hi".isBlank());    // false
    }
}
