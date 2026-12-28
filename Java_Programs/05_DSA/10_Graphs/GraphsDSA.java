/**
 * TOPIC: Graphs — DSA
 *
 * HOW TO RUN:
 *   javac GraphsDSA.java
 *   java GraphsDSA
 *
 * KEY CONCEPTS:
 *   - Graph representation: adjacency list
 *   - BFS (Breadth-First Search) — shortest path in unweighted graph
 *   - DFS (Depth-First Search) — cycle detection, connected components
 *   - Detect cycle (undirected)
 *   - Topological Sort (DAG)
 *   - Shortest path: Dijkstra's algorithm
 */
import java.util.*;

public class GraphsDSA {

    // ── GRAPH (adjacency list, undirected by default) ─────────────────────
    static class Graph {
        private final int vertices;
        private final Map<Integer, List<Integer>> adj = new HashMap<>();

        Graph(int v) {
            this.vertices = v;
            for (int i = 0; i < v; i++) adj.put(i, new ArrayList<>());
        }

        void addEdge(int u, int v) {         // undirected
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        void addDirectedEdge(int u, int v) { // directed
            adj.get(u).add(v);
        }

        // ── BFS — O(V + E) ────────────────────────────────────────────────
        List<Integer> bfs(int start) {
            List<Integer>  order   = new ArrayList<>();
            boolean[]      visited = new boolean[vertices];
            Queue<Integer> queue   = new LinkedList<>();

            visited[start] = true;
            queue.offer(start);

            while (!queue.isEmpty()) {
                int node = queue.poll();
                order.add(node);
                for (int neighbor : adj.get(node)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
            return order;
        }

        // ── DFS — O(V + E) ────────────────────────────────────────────────
        List<Integer> dfs(int start) {
            List<Integer> order   = new ArrayList<>();
            boolean[]     visited = new boolean[vertices];
            dfsHelper(start, visited, order);
            return order;
        }

        private void dfsHelper(int node, boolean[] visited, List<Integer> order) {
            visited[node] = true;
            order.add(node);
            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) dfsHelper(neighbor, visited, order);
            }
        }

        // ── CONNECTED COMPONENTS ──────────────────────────────────────────
        int countComponents() {
            boolean[] visited = new boolean[vertices];
            int count = 0;
            for (int i = 0; i < vertices; i++) {
                if (!visited[i]) {
                    dfsHelper(i, visited, new ArrayList<>());
                    count++;
                }
            }
            return count;
        }

        // ── CYCLE DETECTION (undirected) ──────────────────────────────────
        boolean hasCycle() {
            boolean[] visited = new boolean[vertices];
            for (int i = 0; i < vertices; i++) {
                if (!visited[i] && cycleHelper(i, visited, -1)) return true;
            }
            return false;
        }

        private boolean cycleHelper(int node, boolean[] visited, int parent) {
            visited[node] = true;
            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    if (cycleHelper(neighbor, visited, node)) return true;
                } else if (neighbor != parent) {
                    return true; // found a back edge
                }
            }
            return false;
        }

        // ── TOPOLOGICAL SORT (for directed acyclic graphs) ─────────────────
        List<Integer> topologicalSort() {
            boolean[]     visited = new boolean[vertices];
            Deque<Integer> stack  = new ArrayDeque<>();
            for (int i = 0; i < vertices; i++) {
                if (!visited[i]) topoHelper(i, visited, stack);
            }
            List<Integer> result = new ArrayList<>();
            while (!stack.isEmpty()) result.add(stack.pop());
            return result;
        }

        private void topoHelper(int node, boolean[] visited, Deque<Integer> stack) {
            visited[node] = true;
            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) topoHelper(neighbor, visited, stack);
            }
            stack.push(node);
        }

        // ── SHORTEST PATH — BFS (unweighted) ──────────────────────────────
        int[] shortestPath(int src) {
            int[]          dist    = new int[vertices];
            Arrays.fill(dist, -1);
            Queue<Integer> queue   = new LinkedList<>();
            dist[src] = 0;
            queue.offer(src);
            while (!queue.isEmpty()) {
                int node = queue.poll();
                for (int neighbor : adj.get(node)) {
                    if (dist[neighbor] == -1) {
                        dist[neighbor] = dist[node] + 1;
                        queue.offer(neighbor);
                    }
                }
            }
            return dist;
        }
    }

    // ── DIJKSTRA'S — weighted graph shortest path O((V+E) log V) ──────────
    static int[] dijkstra(int[][] graph, int src) {
        int n = graph.length;
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // PriorityQueue: [distance, node]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, src});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0], u = curr[1];
            if (d > dist[u]) continue; // outdated entry
            for (int v = 0; v < n; v++) {
                if (graph[u][v] != 0 && dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {

        // Graph:  0 -- 1 -- 3
        //         |    |
        //         2 -- 4
        Graph g = new Graph(5);
        g.addEdge(0, 1); g.addEdge(0, 2);
        g.addEdge(1, 3); g.addEdge(1, 4);
        g.addEdge(2, 4);

        System.out.println("=== BFS from 0 ===");
        System.out.println(g.bfs(0)); // [0, 1, 2, 3, 4]

        System.out.println("\n=== DFS from 0 ===");
        System.out.println(g.dfs(0)); // [0, 1, 3, 4, 2]

        System.out.println("\n=== Cycle Detection ===");
        System.out.println("Has cycle: " + g.hasCycle()); // true (0-1-4-2-0)

        Graph acyclic = new Graph(4);
        acyclic.addEdge(0, 1); acyclic.addEdge(1, 2); acyclic.addEdge(2, 3);
        System.out.println("Acyclic graph has cycle: " + acyclic.hasCycle()); // false

        System.out.println("\n=== Connected Components ===");
        Graph disconnected = new Graph(6);
        disconnected.addEdge(0, 1); disconnected.addEdge(1, 2);
        disconnected.addEdge(3, 4);
        // node 5 is isolated
        System.out.println("Components: " + disconnected.countComponents()); // 3

        System.out.println("\n=== Topological Sort (DAG) ===");
        // DAG: 5→0, 5→2, 4→0, 4→1, 2→3, 3→1
        Graph dag = new Graph(6);
        dag.addDirectedEdge(5, 0); dag.addDirectedEdge(5, 2);
        dag.addDirectedEdge(4, 0); dag.addDirectedEdge(4, 1);
        dag.addDirectedEdge(2, 3); dag.addDirectedEdge(3, 1);
        System.out.println("Topo sort: " + dag.topologicalSort());

        System.out.println("\n=== Shortest Path (BFS, unweighted) ===");
        int[] dist = g.shortestPath(0);
        for (int i = 0; i < dist.length; i++) {
            System.out.println("  0 → " + i + " : " + dist[i] + " edges");
        }

        System.out.println("\n=== Dijkstra's Shortest Path ===");
        int[][] weighted = {
            {0, 4, 0, 0, 8},
            {4, 0, 8, 0, 11},
            {0, 8, 0, 7, 0},
            {0, 0, 7, 0, 9},
            {8, 11, 0, 9, 0}
        };
        int[] dijDist = dijkstra(weighted, 0);
        for (int i = 0; i < dijDist.length; i++) {
            System.out.println("  0 → " + i + " : " + dijDist[i]);
        }
    }
}
