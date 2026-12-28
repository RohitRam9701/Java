/**
 * TOPIC: LinkedList — Built from scratch
 *
 * HOW TO RUN:
 *   javac LinkedListDSA.java
 *   java LinkedListDSA
 *
 * OPERATIONS: insert, delete, reverse, detect cycle, find middle
 */

public class LinkedListDSA {

    // ── NODE ─────────────────────────────────────────────────────────────
    static class Node {
        int  data;
        Node next;
        Node(int data) { this.data = data; this.next = null; }
    }

    // ── LINKED LIST ───────────────────────────────────────────────────────
    static class LinkedList {
        Node head;

        // Add to end — O(n)
        void addLast(int data) {
            Node newNode = new Node(data);
            if (head == null) { head = newNode; return; }
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = newNode;
        }

        // Add to front — O(1)
        void addFirst(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }

        // Delete by value — O(n)
        void delete(int data) {
            if (head == null) return;
            if (head.data == data) { head = head.next; return; }
            Node cur = head;
            while (cur.next != null && cur.next.data != data) cur = cur.next;
            if (cur.next != null) cur.next = cur.next.next;
        }

        // Reverse in-place — O(n)
        void reverse() {
            Node prev = null, cur = head, next;
            while (cur != null) {
                next     = cur.next;
                cur.next = prev;
                prev     = cur;
                cur      = next;
            }
            head = prev;
        }

        // Find middle using slow/fast pointer — O(n)
        Node findMiddle() {
            Node slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }

        // Detect cycle — Floyd's algorithm — O(n)
        boolean hasCycle() {
            Node slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) return true;
            }
            return false;
        }

        // Print list
        void print() {
            Node cur = head;
            while (cur != null) {
                System.out.print(cur.data);
                if (cur.next != null) System.out.print(" → ");
                cur = cur.next;
            }
            System.out.println(" → null");
        }

        int size() {
            int count = 0;
            Node cur = head;
            while (cur != null) { count++; cur = cur.next; }
            return count;
        }
    }

    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        System.out.println("=== Build List ===");
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        list.print();  // 1 → 2 → 3 → 4 → 5 → null

        System.out.println("\n=== Add First ===");
        list.addFirst(0);
        list.print();  // 0 → 1 → 2 → 3 → 4 → 5 → null

        System.out.println("\n=== Delete 3 ===");
        list.delete(3);
        list.print();  // 0 → 1 → 2 → 4 → 5 → null

        System.out.println("\n=== Find Middle ===");
        Node mid = list.findMiddle();
        System.out.println("Middle: " + mid.data);

        System.out.println("\n=== Reverse ===");
        list.reverse();
        list.print();  // 5 → 4 → 2 → 1 → 0 → null

        System.out.println("\n=== Cycle Detection ===");
        System.out.println("Has cycle: " + list.hasCycle()); // false

        // Create a cycle manually for testing
        LinkedList cycleList = new LinkedList();
        cycleList.addLast(1);
        cycleList.addLast(2);
        cycleList.addLast(3);
        cycleList.addLast(4);
        // Manually create cycle: 4 → 2
        cycleList.head.next.next.next.next = cycleList.head.next;
        System.out.println("Cycle list has cycle: " + cycleList.hasCycle()); // true

        System.out.println("\n=== Size ===");
        System.out.println("Size: " + list.size());
    }
}
