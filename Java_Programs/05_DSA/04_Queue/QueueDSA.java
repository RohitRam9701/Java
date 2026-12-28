/**
 * TOPIC: Queue — DSA
 *
 * HOW TO RUN:
 *   javac QueueDSA.java
 *   java QueueDSA
 *
 * KEY CONCEPTS:
 *   - Queue: FIFO (First In First Out)
 *   - Implement Queue using LinkedList and ArrayDeque
 *   - Circular Queue from scratch
 *   - Priority Queue (min-heap)
 *   - BFS using Queue
 */
import java.util.*;

public class QueueDSA {

    // ── CIRCULAR QUEUE (built from scratch using array) ───────────────────
    static class CircularQueue {
        private int[] arr;
        private int front, rear, size, capacity;

        CircularQueue(int capacity) {
            this.capacity = capacity;
            arr   = new int[capacity];
            front = 0;
            rear  = -1;
            size  = 0;
        }

        boolean enqueue(int val) {
            if (isFull()) { System.out.println("Queue full!"); return false; }
            rear = (rear + 1) % capacity;   // wrap around
            arr[rear] = val;
            size++;
            return true;
        }

        int dequeue() {
            if (isEmpty()) throw new NoSuchElementException("Queue empty!");
            int val = arr[front];
            front = (front + 1) % capacity; // wrap around
            size--;
            return val;
        }

        int peek()      { if (isEmpty()) throw new NoSuchElementException(); return arr[front]; }
        boolean isEmpty() { return size == 0; }
        boolean isFull()  { return size == capacity; }
        int size()        { return size; }

        @Override
        public String toString() {
            if (isEmpty()) return "[]";
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < size; i++) {
                sb.append(arr[(front + i) % capacity]);
                if (i < size - 1) sb.append(", ");
            }
            return sb.append("]").toString();
        }
    }

    // ── BFS using Queue ───────────────────────────────────────────────────
    // Returns BFS traversal order of a simple adjacency-list graph
    static List<Integer> bfs(Map<Integer, List<Integer>> graph, int start) {
        List<Integer>  visited = new ArrayList<>();
        Set<Integer>   seen    = new HashSet<>();
        Queue<Integer> queue   = new LinkedList<>();

        queue.offer(start);
        seen.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            visited.add(node);

            for (int neighbor : graph.getOrDefault(node, List.of())) {
                if (!seen.contains(neighbor)) {
                    seen.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
        return visited;
    }

    public static void main(String[] args) {

        // ── Java built-in Queue (LinkedList) ──────────────────────────────
        System.out.println("=== Queue via LinkedList ===");
        Queue<String> queue = new LinkedList<>();
        queue.offer("Task-1");
        queue.offer("Task-2");
        queue.offer("Task-3");
        System.out.println("Queue:   " + queue);
        System.out.println("Peek:    " + queue.peek());   // front, no remove
        System.out.println("Poll:    " + queue.poll());   // remove front
        System.out.println("After:   " + queue);

        // ── ArrayDeque (faster than LinkedList for Queue) ─────────────────
        System.out.println("\n=== Queue via ArrayDeque ===");
        Deque<Integer> dq = new ArrayDeque<>();
        dq.offer(10); dq.offer(20); dq.offer(30);
        System.out.println("Front: " + dq.peekFirst() + ", Back: " + dq.peekLast());
        dq.offerFirst(5);   // add to front (Deque feature)
        dq.offerLast(40);   // add to back
        System.out.println("After offerFirst(5) + offerLast(40): " + dq);

        // ── Circular Queue ────────────────────────────────────────────────
        System.out.println("\n=== Circular Queue (capacity 4) ===");
        CircularQueue cq = new CircularQueue(4);
        cq.enqueue(1); cq.enqueue(2); cq.enqueue(3); cq.enqueue(4);
        cq.enqueue(5); // full — shows message
        System.out.println("Queue:      " + cq);
        System.out.println("Dequeue:    " + cq.dequeue());
        System.out.println("Enqueue 5:  "); cq.enqueue(5);
        System.out.println("Queue:      " + cq);
        System.out.println("Size:       " + cq.size());

        // ── Priority Queue (min-heap by default) ──────────────────────────
        System.out.println("\n=== Priority Queue (min-heap) ===");
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(30); pq.offer(10); pq.offer(20); pq.offer(5);
        System.out.print("Poll order (ascending): ");
        while (!pq.isEmpty()) System.out.print(pq.poll() + " ");
        System.out.println();

        // Max-heap using reverse order
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Comparator.reverseOrder());
        maxPQ.offer(30); maxPQ.offer(10); maxPQ.offer(20); maxPQ.offer(5);
        System.out.print("Poll order (descending): ");
        while (!maxPQ.isEmpty()) System.out.print(maxPQ.poll() + " ");
        System.out.println();

        // ── BFS using Queue ───────────────────────────────────────────────
        System.out.println("\n=== BFS Traversal ===");
        //  Graph:  1 - 2 - 4
        //          |   |
        //          3 - 5
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, List.of(2, 3));
        graph.put(2, List.of(1, 4, 5));
        graph.put(3, List.of(1, 5));
        graph.put(4, List.of(2));
        graph.put(5, List.of(2, 3));
        System.out.println("BFS from 1: " + bfs(graph, 1));
    }
}
