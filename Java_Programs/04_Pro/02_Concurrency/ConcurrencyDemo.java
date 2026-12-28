/**
 * TOPIC: Concurrency — java.util.concurrent
 *
 * HOW TO RUN:
 *   javac ConcurrencyDemo.java
 *   java ConcurrencyDemo
 *
 * KEY CONCEPTS:
 *   - ExecutorService: thread pool management
 *   - Future / Callable: submit tasks and get results
 *   - CompletableFuture: async pipelines (Java 8+)
 *   - ReentrantLock: explicit lock control
 *   - CountDownLatch: wait for multiple threads to finish
 *   - Atomic variables: lock-free thread-safe counters
 *   - BlockingQueue: producer-consumer pattern
 */
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

public class ConcurrencyDemo {

    // ── CALLABLE TASK (returns a value unlike Runnable) ───────────────────
    static class FactorialTask implements Callable<Long> {
        private final int n;
        FactorialTask(int n) { this.n = n; }

        @Override
        public Long call() throws Exception {
            long result = 1;
            for (int i = 2; i <= n; i++) result *= i;
            Thread.sleep(100); // simulate work
            System.out.println("  Factorial(" + n + ") = " + result +
                               "  [" + Thread.currentThread().getName() + "]");
            return result;
        }
    }

    // ── REENTRANT LOCK DEMO ───────────────────────────────────────────────
    static class SafeCounter {
        private int count = 0;
        private final ReentrantLock lock = new ReentrantLock();

        public void increment() {
            lock.lock();
            try {
                count++;
            } finally {
                lock.unlock(); // always release in finally
            }
        }

        public int getCount() { return count; }
    }

    // ── PRODUCER-CONSUMER with BlockingQueue ──────────────────────────────
    static class Producer implements Runnable {
        private final BlockingQueue<Integer> queue;
        Producer(BlockingQueue<Integer> queue) { this.queue = queue; }

        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                try {
                    queue.put(i);
                    System.out.println("  Produced: " + i);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    static class Consumer implements Runnable {
        private final BlockingQueue<Integer> queue;
        Consumer(BlockingQueue<Integer> queue) { this.queue = queue; }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                try {
                    int val = queue.take(); // blocks until item available
                    System.out.println("  Consumed: " + val);
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {

        // ── 1. EXECUTOR SERVICE (Fixed Thread Pool) ───────────────────────
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║  1. ExecutorService + Callable   ║");
        System.out.println("╚══════════════════════════════════╝");

        ExecutorService pool = Executors.newFixedThreadPool(3);
        List<Future<Long>> futures = new ArrayList<>();

        for (int n : new int[]{5, 8, 10, 12, 15}) {
            futures.add(pool.submit(new FactorialTask(n)));
        }

        System.out.println("Tasks submitted. Collecting results...");
        for (Future<Long> f : futures) {
            f.get(); // blocks until result is available
        }
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        // ── 2. COMPLETABLEFUTURE (async non-blocking) ─────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  2. CompletableFuture            ║");
        System.out.println("╚══════════════════════════════════╝");

        CompletableFuture<String> cf = CompletableFuture
            .supplyAsync(() -> {
                sleep(200);
                return "user:42";
            })
            .thenApply(userId -> {
                sleep(100);
                return "Alice"; // simulate DB lookup by userId
            })
            .thenApply(name -> "Hello, " + name + "!")
            .exceptionally(ex -> "Error: " + ex.getMessage());

        System.out.println("  Result: " + cf.get());

        // Combine two async tasks
        CompletableFuture<Integer> price  = CompletableFuture.supplyAsync(() -> { sleep(150); return 100; });
        CompletableFuture<Double>  tax    = CompletableFuture.supplyAsync(() -> { sleep(100); return 0.18; });
        CompletableFuture<Double>  total  = price.thenCombine(tax, (p, t) -> p + (p * t));

        System.out.printf("  Price: $%d | Tax: 18%% | Total: $%.2f%n", price.get(), total.get());

        // Run all tasks and wait
        CompletableFuture<Void> allDone = CompletableFuture.allOf(
            CompletableFuture.runAsync(() -> { sleep(100); System.out.println("  Task A done"); }),
            CompletableFuture.runAsync(() -> { sleep(150); System.out.println("  Task B done"); }),
            CompletableFuture.runAsync(() -> { sleep( 50); System.out.println("  Task C done"); })
        );
        allDone.get(); // wait for all three

        // ── 3. ATOMIC VARIABLES ───────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  3. AtomicInteger (lock-free)    ║");
        System.out.println("╚══════════════════════════════════╝");

        AtomicInteger atomicCounter = new AtomicInteger(0);
        ExecutorService atomicPool  = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 1000; i++) {
            atomicPool.submit(atomicCounter::incrementAndGet);
        }
        atomicPool.shutdown();
        atomicPool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("  AtomicInteger after 1000 increments: " + atomicCounter.get()); // always 1000

        // ── 4. REENTRANT LOCK ─────────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  4. ReentrantLock                ║");
        System.out.println("╚══════════════════════════════════╝");

        SafeCounter counter   = new SafeCounter();
        ExecutorService lPool = Executors.newFixedThreadPool(4);

        for (int i = 0; i < 500; i++) {
            lPool.submit(counter::increment);
        }
        lPool.shutdown();
        lPool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("  ReentrantLock counter after 500 increments: " + counter.getCount()); // 500

        // ── 5. COUNTDOWNLATCH ─────────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  5. CountDownLatch               ║");
        System.out.println("╚══════════════════════════════════╝");

        int numWorkers    = 3;
        CountDownLatch latch = new CountDownLatch(numWorkers);

        for (int i = 1; i <= numWorkers; i++) {
            final int id = i;
            new Thread(() -> {
                sleep(id * 100);
                System.out.println("  Worker-" + id + " finished setup.");
                latch.countDown(); // decrement latch count
            }).start();
        }

        System.out.println("  Main thread waiting for all workers...");
        latch.await(); // blocks until count reaches 0
        System.out.println("  All workers ready! Main continues.");

        // ── 6. BLOCKINGQUEUE (Producer-Consumer) ──────────────────────────
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║  6. BlockingQueue Producer-Consumer ║");
        System.out.println("╚══════════════════════════════════╝");

        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(3); // capacity 3
        Thread producerThread = new Thread(new Producer(queue), "Producer");
        Thread consumerThread = new Thread(new Consumer(queue), "Consumer");

        producerThread.start();
        consumerThread.start();
        producerThread.join();
        consumerThread.join();

        System.out.println("\nAll concurrency demos complete.");
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
