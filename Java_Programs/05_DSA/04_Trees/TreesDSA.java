/**
 * TOPIC: Binary Trees & Binary Search Trees
 *
 * HOW TO RUN:
 *   javac TreesDSA.java
 *   java TreesDSA
 *
 * OPERATIONS:
 *   - Insert, search, delete (BST)
 *   - Inorder / Preorder / Postorder traversal
 *   - Level order (BFS)
 *   - Height, count nodes, check balanced
 */
import java.util.*;

public class TreesDSA {

    static class Node {
        int  data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    // ── INSERT (BST) — O(log n) average ───────────────────────────────────
    static Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) root.left  = insert(root.left,  data);
        else if (data > root.data) root.right = insert(root.right, data);
        return root;
    }

    // ── SEARCH (BST) — O(log n) average ──────────────────────────────────
    static boolean search(Node root, int data) {
        if (root == null) return false;
        if (data == root.data) return true;
        return data < root.data ? search(root.left, data) : search(root.right, data);
    }

    // ── TRAVERSALS ────────────────────────────────────────────────────────
    // Inorder: Left → Root → Right (gives sorted output for BST)
    static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Preorder: Root → Left → Right (useful for copying tree)
    static void preorder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Postorder: Left → Right → Root (useful for deleting tree)
    static void postorder(Node root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    // Level order (BFS) — uses a Queue
    static void levelOrder(Node root) {
        if (root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                Node node = queue.poll();
                System.out.print(node.data + " ");
                if (node.left  != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            System.out.println(); // newline between levels
        }
    }

    // ── HEIGHT of tree — O(n) ─────────────────────────────────────────────
    static int height(Node root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    // ── COUNT NODES ───────────────────────────────────────────────────────
    static int countNodes(Node root) {
        if (root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    // ── CHECK IF BALANCED ─────────────────────────────────────────────────
    // Balanced = height difference between subtrees <= 1
    static boolean isBalanced(Node root) {
        return checkHeight(root) != -1;
    }

    static int checkHeight(Node root) {
        if (root == null) return 0;
        int left = checkHeight(root.left);
        if (left == -1) return -1;
        int right = checkHeight(root.right);
        if (right == -1) return -1;
        if (Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }

    // ── LOWEST COMMON ANCESTOR (LCA) ─────────────────────────────────────
    static Node lca(Node root, int a, int b) {
        if (root == null) return null;
        if (root.data == a || root.data == b) return root;

        Node left  = lca(root.left,  a, b);
        Node right = lca(root.right, a, b);

        if (left != null && right != null) return root; // a and b in different subtrees
        return left != null ? left : right;
    }

    public static void main(String[] args) {

        // Build BST:       5
        //                /   \
        //               3     7
        //              / \   / \
        //             2   4 6   9
        Node root = null;
        for (int v : new int[]{5, 3, 7, 2, 4, 6, 9}) {
            root = insert(root, v);
        }

        System.out.println("=== Inorder (sorted for BST) ===");
        inorder(root);  // 2 3 4 5 6 7 9
        System.out.println();

        System.out.println("\n=== Preorder ===");
        preorder(root); // 5 3 2 4 7 6 9
        System.out.println();

        System.out.println("\n=== Postorder ===");
        postorder(root); // 2 4 3 6 9 7 5
        System.out.println();

        System.out.println("\n=== Level Order (BFS) ===");
        levelOrder(root);
        // Level 0: 5
        // Level 1: 3 7
        // Level 2: 2 4 6 9

        System.out.println("=== Search ===");
        System.out.println("Search 4: " + search(root, 4)); // true
        System.out.println("Search 8: " + search(root, 8)); // false

        System.out.println("\n=== Height & Count ===");
        System.out.println("Height: " + height(root));           // 3
        System.out.println("Nodes:  " + countNodes(root));       // 7

        System.out.println("\n=== Is Balanced ===");
        System.out.println("Balanced: " + isBalanced(root));     // true

        System.out.println("\n=== LCA(2, 4) ===");
        Node ancestor = lca(root, 2, 4);
        System.out.println("LCA of 2 and 4: " + ancestor.data); // 3

        System.out.println("\n=== LCA(2, 9) ===");
        ancestor = lca(root, 2, 9);
        System.out.println("LCA of 2 and 9: " + ancestor.data); // 5
    }
}
