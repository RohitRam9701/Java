/**
 * TOPIC: Multithreading
 *
 * HOW TO RUN:
 *   javac MultithreadingDemo.java
 *   java MultithreadingDemo
 *
 * KEY CONCEPTS:
 *   - Thread class (extend Thread)
 *   - Runnable interface (preferred over extending Thread)
 *   - Thread lifecycle: NEW → RUNNABLE → RUNNING → WAITING → TERMINATED
 *   - sleep(), join(), setPriority()
 *   - synchronized keyword — prevent race conditions
 *   - Race condition demo
 */

// ── METHOD 1: Extend Thread ───────────────────────────────────────────────────
class CounterThread extends Thread {

    private String name;
    private int    limit;

    public CounterThread(String name, int limit) {
        this.name  = name;
        this.limit = limit;
    }

    @Override
    public void run() {
        for (int i = 1; i <= limit; i++) {
            System.out.println(name + " → count: " + i);
            try {
                Thread.sleep(100); // pause 100ms between counts
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(name + " was interrupted.");
            }
        }
        System.out.println(name + " finished.");
    }
}

// ── METHOD 2: Implement Runnable (preferred) ──────────────────────────────────
class PrinterTask implements Runnable {

    private String message;
    private int    times;

    public PrinterTask(String message, int times) {
        this.message = message;
        this.times   = times;
    }

    @Override
    public void run() {
        for (int i = 0; i < times; i++) {
            System.out.println(Thread.currentThread().getName() + " → " + message);
            try { Thread.sleep(150); } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

// ── SYNCHRONIZED — Shared resource (Bank Account) ────────────────────────────
class SharedBankAccount {

    private double balance;

    public SharedBankAccount(double balance) {
        this.balance = balance;
    }

    // synchronized prevents multiple threads from running this at the same time
    public synchronized void deposit(double amount, String threadName) {
        double temp = balance;
        System.out.println(threadName + " depositing $" + amount + " (current: $" + temp + ")");
        try { Thread.sleep(50); } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        balance = temp + amount;
        System.out.println(threadName + " done. New balance: $" + balance);
    }

    public synchronized void withdraw(double amount, String threadName) {
        if (balance >= amount) {
            double temp = balance;
            System.out.println(threadName + " withdrawing $" + amount + " (current: $" + temp + ")");
            try { Thread.sleep(50); } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            balance = temp - amount;
            System.out.println(threadName + " done. New balance: $" + balance);
        } else {
            System.out.println(threadName + " — insufficient funds!");
        }
    }

    public double getBalance() { return balance; }
}

// ── MAIN CLASS ────────────────────────────────────────────────────────────────
public class MultithreadingDemo {

    public static void main(String[] args) throws InterruptedException {

        // ── THREAD LIFECYCLE ─────────────────────────────────────────────
        System.out.println("=== Thread States ===");
        Thread t = new Thread(() -> System.out.println("Running thread!"));
        System.out.println("Before start: " + t.getState()); // NEW
        t.start();
        System.out.println("After  start: " + t.getState()); // RUNNABLE or TERMINATED
        t.join(); // wait for t to finish
        System.out.println("After  join:  " + t.getState()); // TERMINATED

        // ── METHOD 1: Extend Thread ───────────────────────────────────────
        System.out.println("\n=== Extend Thread ===");
        CounterThread thread1 = new CounterThread("Thread-A", 3);
        CounterThread thread2 = new CounterThread("Thread-B", 3);

        thread1.start();
        thread2.start();

        thread1.join(); // main thread waits for thread1 to finish
        thread2.join();

        // ── METHOD 2: Implement Runnable ──────────────────────────────────
        System.out.println("\n=== Runnable Interface ===");
        Thread t1 = new Thread(new PrinterTask("Hello", 3), "Worker-1");
        Thread t2 = new Thread(new PrinterTask("World", 3), "Worker-2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        // ── LAMBDA THREAD ─────────────────────────────────────────────────
        System.out.println("\n=== Lambda Thread ===");
        Thread lambdaThread = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Lambda thread: " + i);
                try { Thread.sleep(100); } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        lambdaThread.start();
        lambdaThread.join();

        // ── THREAD PRIORITY ───────────────────────────────────────────────
        System.out.println("\n=== Thread Priority ===");
        Thread lowPriority  = new Thread(() -> System.out.println("Low  priority thread ran"));
        Thread highPriority = new Thread(() -> System.out.println("High priority thread ran"));
        lowPriority.setPriority(Thread.MIN_PRIORITY);   // 1
        highPriority.setPriority(Thread.MAX_PRIORITY);  // 10
        lowPriority.start();
        highPriority.start();
        lowPriority.join();
        highPriority.join();

        // ── SYNCHRONIZED: prevent race condition ──────────────────────────
        System.out.println("\n=== Synchronized (Thread-safe Bank Account) ===");
        SharedBankAccount account = new SharedBankAccount(1000.0);

        Thread depositor = new Thread(() -> {
            account.deposit(500.0, "Depositor");
            account.deposit(200.0, "Depositor");
        });

        Thread withdrawer = new Thread(() -> {
            account.withdraw(300.0, "Withdrawer");
            account.withdraw(400.0, "Withdrawer");
        });

        depositor.start();
        withdrawer.start();
        depositor.join();
        withdrawer.join();

        System.out.println("Final balance: $" + account.getBalance());

        System.out.println("\n=== Main thread done ===");
    }
}
