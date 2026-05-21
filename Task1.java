import java.util.*;

public class Task1 {
    static class Edge {
        char target;
        int weight;

        Edge(char target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    static class Graph {
        private final Map<Character, List<Edge>> adjList = new TreeMap<>();

        public void addVertex(char v) {
            adjList.putIfAbsent(v, new ArrayList<>());
        }

        public void addEdge(char source, char destination, int weight) {
            addVertex(source);
            addVertex(destination);
            adjList.get(source).add(new Edge(destination, weight));
            adjList.get(destination).add(new Edge(source, weight));
        }

        public void printAdjacencyList() {
            for (var entry : adjList.entrySet()) {
                System.out.print(entry.getKey() + ": ");
                for (Edge edge : entry.getValue()) {
                    System.out.print(edge.target + "(" + edge.weight + ") ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph();
        graph.addEdge('B', 'A', 11);
        graph.addEdge('C', 'B', 4);
        graph.addEdge('D', 'A', 14);
        graph.addEdge('E', 'A', 8);
        graph.addEdge('F', 'B', 14);
        graph.addEdge('D', 'E', 11);
        graph.addEdge('F', 'E', 13);

        graph.printAdjacencyList();
    }
}