import java.util.*;

public class Task3 {
    static class Edge {
        char to;
        int weight;
        Edge(char to, int weight) { this.to = to; this.weight = weight; }
    }

    static class Node implements Comparable<Node> {
        char id;
        int dist;
        Node(char id, int dist) { this.id = id; this.dist = dist; }
        public int compareTo(Node other) { return Integer.compare(this.dist, other.dist); }
    }

    public static void main(String[] args) {
        Map<Character, List<Edge>> graph = new HashMap<>();
        char[] vertices = {'A', 'B', 'C', 'D', 'E', 'F'};
        for (char v : vertices) graph.put(v, new ArrayList<>());

        addEdge(graph, 'B', 'A', 11);
        addEdge(graph, 'C', 'B', 4);
        addEdge(graph, 'D', 'A', 14);
        addEdge(graph, 'E', 'A', 8);
        addEdge(graph, 'F', 'B', 14);
        addEdge(graph, 'D', 'E', 11);
        addEdge(graph, 'F', 'E', 13);

        char startNode = 'B';
        Map<Character, Integer> distances = new HashMap<>();
        Map<Character, Character> prev = new HashMap<>();
        for (char v : vertices) distances.put(v, Integer.MAX_VALUE);

        PriorityQueue<Node> pq = new PriorityQueue<>();
        distances.put(startNode, 0);
        pq.add(new Node(startNode, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            if (current.dist > distances.get(current.id)) continue;

            for (Edge edge : graph.get(current.id)) {
                int newDist = distances.get(current.id) + edge.weight;
                if (newDist < distances.get(edge.to)) {
                    distances.put(edge.to, newDist);
                    prev.put(edge.to, current.id);
                    pq.add(new Node(edge.to, newDist));
                }
            }
        }

        for (char v : vertices) {
            System.out.print("To " + v + ": Distance = " + distances.get(v) + ", Path = ");
            printPath(v, prev);
            System.out.println();
        }
    }

    private static void addEdge(Map<Character, List<Edge>> g, char u, char v, int w) {
        g.get(u).add(new Edge(v, w));
        g.get(v).add(new Edge(u, w));
    }

    private static void printPath(char target, Map<Character, Character> prev) {
        LinkedList<Character> path = new LinkedList<>();
        for (Character at = target; at != null; at = prev.get(at)) path.addFirst(at);
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i) + (i < path.size() - 1 ? " -> " : ""));
        }
    }
}