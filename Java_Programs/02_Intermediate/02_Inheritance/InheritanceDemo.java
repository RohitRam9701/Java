/**
 * TOPIC: Inheritance — extends, super, Method Overriding, Polymorphism
 *
 * HOW TO RUN:
 *   javac InheritanceDemo.java
 *   java InheritanceDemo
 *
 * KEY CONCEPTS:
 *   - extends keyword: child class inherits parent class
 *   - super keyword: call parent constructor or method
 *   - Method overriding: child redefines parent's method
 *   - @Override annotation
 *   - Polymorphism: parent reference → child object
 *   - instanceof operator
 */

// ── PARENT (BASE) CLASS ──────────────────────────────────────────────────────
class Animal {

    protected String name;
    protected int    age;

    public Animal(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    // Method to be overridden by subclasses
    public void speak() {
        System.out.println(name + " makes a generic animal sound.");
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void sleep() {
        System.out.println(name + " is sleeping.");
    }

    @Override
    public String toString() {
        return "Animal{name='" + name + "', age=" + age + "}";
    }
}

// ── CHILD CLASS: Dog ─────────────────────────────────────────────────────────
class Dog extends Animal {

    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age); // call parent constructor FIRST
        this.breed = breed;
    }

    // Override parent method
    @Override
    public void speak() {
        System.out.println(name + " says: Woof! Woof!");
    }

    // Dog-specific method
    public void fetch() {
        System.out.println(name + " fetches the ball!");
    }

    @Override
    public String toString() {
        return "Dog{name='" + name + "', age=" + age + ", breed='" + breed + "'}";
    }
}

// ── CHILD CLASS: Cat ─────────────────────────────────────────────────────────
class Cat extends Animal {

    private boolean isIndoor;

    public Cat(String name, int age, boolean isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }

    @Override
    public void speak() {
        System.out.println(name + " says: Meow~");
    }

    public void purr() {
        System.out.println(name + " is purring...");
    }

    @Override
    public String toString() {
        return "Cat{name='" + name + "', age=" + age + ", indoor=" + isIndoor + "}";
    }
}

// ── CHILD CLASS: Bird ────────────────────────────────────────────────────────
class Bird extends Animal {

    private boolean canFly;

    public Bird(String name, int age, boolean canFly) {
        super(name, age);
        this.canFly = canFly;
    }

    @Override
    public void speak() {
        System.out.println(name + " says: Tweet tweet!");
    }

    public void fly() {
        if (canFly) {
            System.out.println(name + " is flying high!");
        } else {
            System.out.println(name + " cannot fly.");
        }
    }
}

// ── MAIN CLASS ────────────────────────────────────────────────────────────────
public class InheritanceDemo {

    public static void main(String[] args) {

        // Create specific animal objects
        Dog  dog  = new Dog("Rex",    3, "German Shepherd");
        Cat  cat  = new Cat("Whiskers", 5, true);
        Bird bird = new Bird("Tweety", 2, true);

        System.out.println("=== Object Details ===");
        System.out.println(dog);
        System.out.println(cat);

        System.out.println("\n=== Individual Actions ===");
        dog.speak();
        dog.fetch();
        cat.speak();
        cat.purr();
        bird.speak();
        bird.fly();

        // ── POLYMORPHISM ──────────────────────────────────────────────────
        // Parent reference can point to any child object
        System.out.println("\n=== Polymorphism (Animal array) ===");
        Animal[] animals = { dog, cat, bird, new Dog("Buddy", 1, "Poodle") };

        for (Animal a : animals) {
            a.speak(); // calls overridden version for each actual type
        }

        // ── instanceof ────────────────────────────────────────────────────
        System.out.println("\n=== instanceof Check ===");
        for (Animal a : animals) {
            if (a instanceof Dog d) {
                // Pattern variable 'd' (Java 16+)
                System.out.println(d.name + " is a Dog.");
                d.fetch();
            } else if (a instanceof Cat c) {
                System.out.println(c.name + " is a Cat.");
            } else if (a instanceof Bird b) {
                System.out.println(b.name + " is a Bird.");
            }
        }

        // ── INHERITED METHODS ─────────────────────────────────────────────
        System.out.println("\n=== Inherited Methods ===");
        dog.eat();   // inherited from Animal
        dog.sleep(); // inherited from Animal
    }
}
