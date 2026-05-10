import java.util.*;

public class Assignment4Solution {

    // ---------- TASK 1, 2, 3: DFS and BFS ----------

    private static final Map<String, List<String>> graph = new LinkedHashMap<>();

    public static void main(String[] args) {
        buildGraph();

        System.out.println("TASK 1: DFS from A");
        System.out.print("DFS order: ");
        dfs("A", new HashSet<>());
        System.out.println("\nExpected: A C B E G F D");

        System.out.println();

        System.out.println("TASK 2: BFS from A");
        System.out.print("BFS order: ");
        bfs("A");
        System.out.println("\nExpected: A C B D E G F");

        System.out.println();

        System.out.println("TASK 4 and TASK 5: Dijkstra shortest path");
        runDijkstraTask();
    }

    private static void buildGraph() {
        graph.put("A", Arrays.asList("C", "B", "D"));
        graph.put("B", Arrays.asList("A", "C", "E", "G"));
        graph.put("C", Arrays.asList("A", "B", "D"));
        graph.put("D", Arrays.asList("C", "A"));
        graph.put("E", Arrays.asList("G", "F", "B"));
        graph.put("F", Arrays.asList("G", "E"));
        graph.put("G", Arrays.asList("F", "B"));
    }

    private static void dfs(String vertex, Set<String> visited) {
        visited.add(vertex);
        System.out.print(vertex + " ");

        for (String neighbor : graph.get(vertex)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited);
            }
        }
    }

    private static void bfs(String source) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(source);
        queue.add(source);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " ");

            for (String neighbor : graph.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    // ---------- TASK 4, 5: Dijkstra Algorithm ----------

    static class Edge {
        String target;
        int weight;

        Edge(String target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    private static void runDijkstraTask() {
        Map<String, List<Edge>> roadNetwork = new HashMap<>();

        addEdge(roadNetwork, "Edinburgh", "Stirling", 50);
        addEdge(roadNetwork, "Stirling", "Perth", 40);
        addEdge(roadNetwork, "Perth", "Dundee", 60);
        addEdge(roadNetwork, "Edinburgh", "Perth", 100);
        addEdge(roadNetwork, "Edinburgh", "Glasgow", 70);
        addEdge(roadNetwork, "Glasgow", "Stirling", 50);

        dijkstra(roadNetwork, "Edinburgh", "Dundee");
    }

    private static void addEdge(Map<String, List<Edge>> graph, String from, String to, int weight) {
        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());

        graph.get(from).add(new Edge(to, weight));
        graph.get(to).add(new Edge(from, weight));
    }

    private static void dijkstra(Map<String, List<Edge>> graph, String start, String end) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        for (String vertex : graph.keySet()) {
            distances.put(vertex, Integer.MAX_VALUE);
        }

        distances.put(start, 0);

        PriorityQueue<String> queue = new PriorityQueue<>(Comparator.comparingInt(distances::get));
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            for (Edge edge : graph.get(current)) {
                int newDistance = distances.get(current) + edge.weight;

                if (newDistance < distances.get(edge.target)) {
                    distances.put(edge.target, newDistance);
                    previous.put(edge.target, current);
                    queue.add(edge.target);
                }
            }
        }

        List<String> path = new ArrayList<>();
        String current = end;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);

        System.out.println("Shortest path from Edinburgh to Dundee:");
        System.out.println(String.join(" -> ", path));
        System.out.println("Distance: " + distances.get(end));
        System.out.println("Expected: Edinburgh -> Stirling -> Perth -> Dundee");
        System.out.println("Expected distance: 150");
    }
}
