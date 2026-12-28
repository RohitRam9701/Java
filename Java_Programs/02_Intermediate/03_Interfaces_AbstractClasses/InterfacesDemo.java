/**
 * TOPIC: Interfaces and Abstract Classes
 *
 * HOW TO RUN:
 *   javac InterfacesDemo.java
 *   java InterfacesDemo
 *
 * KEY CONCEPTS:
 *   - abstract class: partially implemented, cannot be instantiated
 *   - interface: contract — defines what a class must do (not how)
 *   - default methods in interfaces (Java 8+)
 *   - A class can implement multiple interfaces
 *   - A class can only extend one abstract class
 */

// ── INTERFACE: Drawable ───────────────────────────────────────────────────────
interface Drawable {
    void draw();                          // abstract method — must implement

    default void display() {              // default method — optional to override
        System.out.println("Displaying shape on screen...");
    }
}

// ── INTERFACE: Resizable ─────────────────────────────────────────────────────
interface Resizable {
    void resize(double factor);
}

// ── ABSTRACT CLASS: Shape ─────────────────────────────────────────────────────
abstract class Shape {

    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    // Abstract method — no body, subclasses MUST implement
    public abstract double area();
    public abstract double perimeter();

    // Concrete method — shared implementation
    public void describe() {
        System.out.printf("Shape: %-12s | Color: %-8s | Area: %6.2f | Perimeter: %.2f%n",
                getClass().getSimpleName(), color, area(), perimeter());
    }
}

// ── CONCRETE CLASS: Circle ────────────────────────────────────────────────────
// Extends abstract class AND implements both interfaces
class Circle extends Shape implements Drawable, Resizable {

    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " circle with radius " + radius);
    }

    @Override
    public void resize(double factor) {
        radius *= factor;
        System.out.println("Circle resized. New radius: " + radius);
    }
}

// ── CONCRETE CLASS: Rectangle ─────────────────────────────────────────────────
class Rectangle extends Shape implements Drawable, Resizable {

    private double width, height;

    public Rectangle(String color, double width, double height) {
        super(color);
        this.width  = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " rectangle (" + width + " x " + height + ")");
    }

    @Override
    public void resize(double factor) {
        width  *= factor;
        height *= factor;
        System.out.println("Rectangle resized to " + width + " x " + height);
    }
}

// ── CONCRETE CLASS: Triangle ──────────────────────────────────────────────────
class Triangle extends Shape implements Drawable {

    private double a, b, c; // three sides

    public Triangle(String color, double a, double b, double c) {
        super(color);
        this.a = a; this.b = b; this.c = c;
    }

    @Override
    public double area() {
        // Heron's formula
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double perimeter() {
        return a + b + c;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " triangle with sides " + a + ", " + b + ", " + c);
    }
}

// ── MAIN CLASS ────────────────────────────────────────────────────────────────
public class InterfacesDemo {

    public static void main(String[] args) {

        Circle    circle = new Circle("Red", 5.0);
        Rectangle rect   = new Rectangle("Blue", 4.0, 6.0);
        Triangle  tri    = new Triangle("Green", 3.0, 4.0, 5.0);

        System.out.println("=== Draw Shapes ===");
        circle.draw();
        rect.draw();
        tri.draw();

        System.out.println("\n=== Shape Descriptions ===");
        circle.describe();
        rect.describe();
        tri.describe();

        System.out.println("\n=== Resize ===");
        circle.resize(2.0);
        rect.resize(0.5);
        System.out.println("After resize:");
        circle.describe();
        rect.describe();

        System.out.println("\n=== Default Interface Method ===");
        circle.display(); // from Drawable interface's default method

        // ── Polymorphism via interface reference ──────────────────────────
        System.out.println("\n=== Interface Polymorphism ===");
        Drawable[] drawables = { circle, rect, tri };
        for (Drawable d : drawables) {
            d.draw();
        }

        // ── Polymorphism via abstract class reference ─────────────────────
        System.out.println("\n=== Abstract Class Polymorphism ===");
        Shape[] shapes = { circle, rect, tri };
        for (Shape s : shapes) {
            s.describe();
        }
    }
}
