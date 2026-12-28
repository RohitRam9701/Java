/**
 * TOPIC: Control Flow — if/else, switch
 *
 * HOW TO RUN:
 *   javac ControlFlowDemo.java
 *   java ControlFlowDemo
 *
 * KEY CONCEPTS:
 *   - if, else if, else
 *   - switch statement (classic & enhanced arrow syntax)
 *   - Nested conditions
 */
public class ControlFlowDemo {

    public static void main(String[] args) {

        // ── IF / ELSE IF / ELSE ──────────────────────────────────────────
        int marks = 82;
        System.out.println("=== Grade Calculator ===");

        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 80) {
            System.out.println("Grade: A");
        } else if (marks >= 70) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F — Please re-attempt");
        }

        // ── NESTED IF ────────────────────────────────────────────────────
        int age = 20;
        boolean hasLicense = true;
        System.out.println("\n=== Driving Eligibility ===");

        if (age >= 18) {
            if (hasLicense) {
                System.out.println("You can drive.");
            } else {
                System.out.println("You are old enough but need a license.");
            }
        } else {
            System.out.println("You are too young to drive.");
        }

        // ── SWITCH STATEMENT (classic) ───────────────────────────────────
        int day = 3;
        System.out.println("\n=== Day Name (classic switch) ===");

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend!");
                break;
            default:
                System.out.println("Invalid day");
        }

        // ── SWITCH EXPRESSION (enhanced, Java 14+) ───────────────────────
        String season = "Summer";
        System.out.println("\n=== Season Info (enhanced switch) ===");

        String description = switch (season) {
            case "Spring"  -> "Flowers bloom, mild weather.";
            case "Summer"  -> "Hot and sunny days.";
            case "Autumn"  -> "Leaves fall, cool breeze.";
            case "Winter"  -> "Cold and possibly snowy.";
            default        -> "Unknown season.";
        };
        System.out.println(season + ": " + description);

        // ── SWITCH WITH STRING ───────────────────────────────────────────
        String command = "start";
        System.out.println("\n=== Command Handler ===");

        switch (command) {
            case "start":
                System.out.println("Starting the engine...");
                break;
            case "stop":
                System.out.println("Stopping the engine...");
                break;
            case "pause":
                System.out.println("Pausing...");
                break;
            default:
                System.out.println("Unknown command: " + command);
        }
    }
}
