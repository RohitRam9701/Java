/**
 * TOPIC: Stack — DSA Patterns
 *
 * HOW TO RUN:
 *   javac StackDSA.java
 *   java StackDSA
 *
 * PATTERNS:
 *   - Balanced brackets
 *   - Next greater element
 *   - Evaluate expression (postfix)
 *   - Min stack
 */
import java.util.*;

public class StackDSA {

    // ── BALANCED BRACKETS ─────────────────────────────────────────────────
    // O(n) time, O(n) space
    static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;
            }
        }
        return stack.isEmpty();
    }

    // ── NEXT GREATER ELEMENT ──────────────────────────────────────────────
    // O(n) time — for each element, find the next larger element to its right
    static int[] nextGreaterElement(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);            // -1 means no greater element

        Deque<Integer> stack = new ArrayDeque<>(); // stores indices
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[i] > arr[stack.peek()]) {
                result[stack.pop()] = arr[i];
            }
            stack.push(i);
        }
        return result;
    }

    // ── EVALUATE POSTFIX EXPRESSION ───────────────────────────────────────
    // O(n) time — postfix avoids parentheses (e.g. "3 4 + 2 *" = 14)
    static int evalPostfix(String expr) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : expr.split(" ")) {
            if (token.matches("-?\\d+")) {
                stack.push(Integer.parseInt(token));
            } else {
                int b = stack.pop(), a = stack.pop();
                switch (token) {
                    case "+" -> stack.push(a + b);
                    case "-" -> stack.push(a - b);
                    case "*" -> stack.push(a * b);
                    case "/" -> stack.push(a / b);
                }
            }
        }
        return stack.pop();
    }

    // ── MIN STACK — supports push, pop, peek, getMin all in O(1) ──────────
    static class MinStack {
        private final Deque<Integer> stack    = new ArrayDeque<>();
        private final Deque<Integer> minStack = new ArrayDeque<>();

        void push(int val) {
            stack.push(val);
            int min = minStack.isEmpty() ? val : Math.min(val, minStack.peek());
            minStack.push(min);
        }

        int pop()    { minStack.pop(); return stack.pop(); }
        int peek()   { return stack.peek(); }
        int getMin() { return minStack.peek(); }
        boolean isEmpty() { return stack.isEmpty(); }
    }

    public static void main(String[] args) {

        System.out.println("=== Balanced Brackets ===");
        System.out.println("{[()]} : " + isBalanced("{[()]}"));  // true
        System.out.println("{[(])} : " + isBalanced("{[(])}"));  // false
        System.out.println("((()))  : " + isBalanced("((()))"));  // true
        System.out.println("(()     : " + isBalanced("(()"));    // false

        System.out.println("\n=== Next Greater Element ===");
        int[] arr = {4, 5, 2, 10, 8};
        int[] nge = nextGreaterElement(arr);
        System.out.println("Input:  " + Arrays.toString(arr));
        System.out.println("NGE:    " + Arrays.toString(nge)); // [5, 10, 10, -1, -1]

        System.out.println("\n=== Evaluate Postfix ===");
        System.out.println("3 4 + 2 *  = " + evalPostfix("3 4 + 2 *"));  // (3+4)*2 = 14
        System.out.println("5 1 2 + 4 * + 3 - = " + evalPostfix("5 1 2 + 4 * + 3 -")); // 14

        System.out.println("\n=== Min Stack ===");
        MinStack ms = new MinStack();
        ms.push(5);
        ms.push(3);
        ms.push(7);
        ms.push(2);
        System.out.println("Stack top: " + ms.peek());   // 2
        System.out.println("Min:       " + ms.getMin()); // 2
        ms.pop();
        System.out.println("After pop — Min: " + ms.getMin()); // 3
        ms.pop();
        System.out.println("After pop — Min: " + ms.getMin()); // 3
    }
}
