/**
 * TOPIC: Hello World — Your First Java Program
 *
 * HOW TO RUN:
 *   javac HelloWorld.java
 *   java HelloWorld
 *
 * KEY CONCEPTS:
 *   - Every Java program starts from the main() method
 *   - public class name must match the filename
 *   - System.out.println() prints text to the console
 */
public class HelloWorld {

    // Entry point of every Java program
    public static void main(String[] args) {

        // Print a simple message
        System.out.println("Hello, World!");

        // println adds a new line; print does not
        System.out.print("Hello ");
        System.out.print("Java!");
        System.out.println(); // just prints a blank new line

        // Print multiple lines
        System.out.println("--------------------");
        System.out.println("Welcome to Java!");
        System.out.println("Let's start learning.");
        System.out.println("--------------------");
    }
}
