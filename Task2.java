import java.util.*;

public class Task2 {
    private static Map<Character, List<Character>> adj = new TreeMap<>();

    public static void addEdge(char u, char v) {
        adj.putIfAbsent(u, new ArrayList<>());
        adj.putIfAbsent(v, new ArrayList<>());
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    public static void dfs(char node, Set<Character> visited) {
        visited.add(node);
        System.out.print(node + " ");
        for (char neighbor : adj.getOrDefault(node, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited);
            }
        }
    }

    public static void bfs(char startNode) {
        Set<Character> visited = new LinkedHashSet<>();
        Queue<Character> queue = new LinkedList<>();

        visited.add(startNode);
        queue.add(startNode);

        while (!queue.isEmpty()) {
            char node = queue.poll();
            System.out.print(node + " ");

            for (char neighbor : adj.getOrDefault(node, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        addEdge('B', 'A'); addEdge('C', 'B'); addEdge('D', 'A');
        addEdge('E', 'A'); addEdge('F', 'B'); addEdge('D', 'E');
        addEdge('F', 'E');

        System.out.print("DFS Order (Starting from D): ");
        dfs('D', new HashSet<>());

        System.out.print("\nBFS Order (Starting from D): ");
        bfs('D');
        System.out.println();
    }
}