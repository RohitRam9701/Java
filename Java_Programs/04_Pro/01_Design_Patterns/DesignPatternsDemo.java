/**
 * TOPIC: Design Patterns
 *
 * HOW TO RUN:
 *   javac DesignPatternsDemo.java
 *   java DesignPatternsDemo
 *
 * PATTERNS COVERED:
 *   Creational  — Singleton, Factory, Builder
 *   Structural  — Decorator, Adapter
 *   Behavioral  — Observer, Strategy
 *
 * Design patterns are reusable solutions to common software design problems.
 */
import java.util.*;

// ═══════════════════════════════════════════════════════════════════════════════
// 1. SINGLETON — only one instance ever exists
// ═══════════════════════════════════════════════════════════════════════════════
class DatabaseConnection {

    private static DatabaseConnection instance; // single shared instance
    private String url;

    private DatabaseConnection(String url) {    // private constructor
        this.url = url;
        System.out.println("  DB connection created: " + url);
    }

    // Thread-safe lazy initialization
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection("jdbc:mysql://localhost:3306/mydb");
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("  Executing on [" + url + "]: " + sql);
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 2. FACTORY — create objects without exposing creation logic
// ═══════════════════════════════════════════════════════════════════════════════
interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    @Override public void send(String msg) {
        System.out.println("  [EMAIL] " + msg);
    }
}

class SmsNotification implements Notification {
    @Override public void send(String msg) {
        System.out.println("  [SMS]   " + msg);
    }
}

class PushNotification implements Notification {
    @Override public void send(String msg) {
        System.out.println("  [PUSH]  " + msg);
    }
}

class NotificationFactory {
    public static Notification create(String type) {
        return switch (type.toLowerCase()) {
            case "email" -> new EmailNotification();
            case "sms"   -> new SmsNotification();
            case "push"  -> new PushNotification();
            default      -> throw new IllegalArgumentException("Unknown type: " + type);
        };
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 3. BUILDER — construct complex objects step-by-step
// ═══════════════════════════════════════════════════════════════════════════════
class Pizza {
    private final String size;
    private final String crust;
    private final List<String> toppings;
    private final boolean extraCheese;

    private Pizza(Builder builder) {
        this.size        = builder.size;
        this.crust       = builder.crust;
        this.toppings    = builder.toppings;
        this.extraCheese = builder.extraCheese;
    }

    @Override
    public String toString() {
        return "Pizza{size=" + size + ", crust=" + crust +
               ", toppings=" + toppings + ", extraCheese=" + extraCheese + "}";
    }

    static class Builder {
        private String       size        = "Medium";
        private String       crust       = "Thin";
        private List<String> toppings    = new ArrayList<>();
        private boolean      extraCheese = false;

        public Builder size(String size)           { this.size = size;               return this; }
        public Builder crust(String crust)         { this.crust = crust;             return this; }
        public Builder topping(String t)           { this.toppings.add(t);           return this; }
        public Builder extraCheese(boolean ec)     { this.extraCheese = ec;          return this; }
        public Pizza build()                       { return new Pizza(this); }
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 4. DECORATOR — add behaviour to objects dynamically
// ═══════════════════════════════════════════════════════════════════════════════
interface Coffee {
    String getDescription();
    double getCost();
}

class SimpleCoffee implements Coffee {
    @Override public String getDescription() { return "Simple Coffee"; }
    @Override public double getCost()        { return 1.00; }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    CoffeeDecorator(Coffee coffee) { this.coffee = coffee; }
}

class MilkDecorator extends CoffeeDecorator {
    MilkDecorator(Coffee coffee) { super(coffee); }
    @Override public String getDescription() { return coffee.getDescription() + ", Milk"; }
    @Override public double getCost()        { return coffee.getCost() + 0.25; }
}

class SugarDecorator extends CoffeeDecorator {
    SugarDecorator(Coffee coffee) { super(coffee); }
    @Override public String getDescription() { return coffee.getDescription() + ", Sugar"; }
    @Override public double getCost()        { return coffee.getCost() + 0.10; }
}

class VanillaDecorator extends CoffeeDecorator {
    VanillaDecorator(Coffee coffee) { super(coffee); }
    @Override public String getDescription() { return coffee.getDescription() + ", Vanilla"; }
    @Override public double getCost()        { return coffee.getCost() + 0.50; }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 5. OBSERVER — notify multiple objects when state changes
// ═══════════════════════════════════════════════════════════════════════════════
interface StockObserver {
    void update(String stock, double price);
}

class StockMarket {
    private final Map<String, Double>    prices    = new HashMap<>();
    private final List<StockObserver>    observers = new ArrayList<>();

    public void addObserver(StockObserver o)    { observers.add(o); }
    public void removeObserver(StockObserver o) { observers.remove(o); }

    public void setPrice(String stock, double price) {
        prices.put(stock, price);
        notifyObservers(stock, price);
    }

    private void notifyObservers(String stock, double price) {
        observers.forEach(o -> o.update(stock, price));
    }
}

class InvestorAlert implements StockObserver {
    private String name;
    InvestorAlert(String name) { this.name = name; }
    @Override public void update(String stock, double price) {
        System.out.printf("  [%s] Alert: %s is now $%.2f%n", name, stock, price);
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// 6. STRATEGY — swap algorithms at runtime
// ═══════════════════════════════════════════════════════════════════════════════
interface SortStrategy {
    void sort(int[] arr);
    default String name() { return getClass().getSimpleName(); }
}

class BubbleSort implements SortStrategy {
    @Override public void sort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j]; arr[j] = arr[j + 1]; arr[j + 1] = t;
                }
    }
}

class SelectionSort implements SortStrategy {
    @Override public void sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++)
                if (arr[j] < arr[minIdx]) minIdx = j;
            int t = arr[minIdx]; arr[minIdx] = arr[i]; arr[i] = t;
        }
    }
}

class Sorter {
    private SortStrategy strategy;
    public void setStrategy(SortStrategy s) { this.strategy = s; }
    public void sort(int[] arr) {
        System.out.println("  Using: " + strategy.name());
        strategy.sort(arr);
        System.out.println("  Result: " + Arrays.toString(arr));
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// MAIN
// ═══════════════════════════════════════════════════════════════════════════════
public class DesignPatternsDemo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║  1. SINGLETON PATTERN        ║");
        System.out.println("╚══════════════════════════════╝");
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        db1.query("SELECT * FROM users");
        System.out.println("  Same instance? " + (db1 == db2)); // true

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║  2. FACTORY PATTERN          ║");
        System.out.println("╚══════════════════════════════╝");
        for (String type : new String[]{"email", "sms", "push"}) {
            Notification n = NotificationFactory.create(type);
            n.send("Your order has been shipped!");
        }

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║  3. BUILDER PATTERN          ║");
        System.out.println("╚══════════════════════════════╝");
        Pizza pizza1 = new Pizza.Builder()
                .size("Large")
                .crust("Stuffed")
                .topping("Pepperoni")
                .topping("Mushrooms")
                .extraCheese(true)
                .build();

        Pizza pizza2 = new Pizza.Builder()
                .size("Small")
                .topping("Basil")
                .build();

        System.out.println("  " + pizza1);
        System.out.println("  " + pizza2);

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║  4. DECORATOR PATTERN        ║");
        System.out.println("╚══════════════════════════════╝");
        Coffee c = new SimpleCoffee();
        System.out.printf("  %-35s $%.2f%n", c.getDescription(), c.getCost());
        c = new MilkDecorator(c);
        System.out.printf("  %-35s $%.2f%n", c.getDescription(), c.getCost());
        c = new SugarDecorator(c);
        System.out.printf("  %-35s $%.2f%n", c.getDescription(), c.getCost());
        c = new VanillaDecorator(new MilkDecorator(new SugarDecorator(new SimpleCoffee())));
        System.out.printf("  %-35s $%.2f%n", c.getDescription(), c.getCost());

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║  5. OBSERVER PATTERN         ║");
        System.out.println("╚══════════════════════════════╝");
        StockMarket market = new StockMarket();
        market.addObserver(new InvestorAlert("Alice"));
        market.addObserver(new InvestorAlert("Bob"));
        market.setPrice("AAPL", 182.50);
        market.setPrice("GOOGL", 140.20);

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║  6. STRATEGY PATTERN         ║");
        System.out.println("╚══════════════════════════════╝");
        Sorter sorter = new Sorter();
        int[] data1 = {5, 3, 8, 1, 9, 2};
        int[] data2 = {7, 4, 6, 2, 1, 8};

        sorter.setStrategy(new BubbleSort());
        sorter.sort(data1);

        sorter.setStrategy(new SelectionSort());
        sorter.sort(data2);
    }
}
