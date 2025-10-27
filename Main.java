import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<String> nodes = Arrays.asList("A", "B", "C", "D", "E");
        List<Edge> edges = Arrays.asList(
                new Edge("A", "B", 4),
                new Edge("A", "C", 3),
                new Edge("B", "C", 2),
                new Edge("B", "D", 5),
                new Edge("C", "D", 7),
                new Edge("C", "E", 8),
                new Edge("D", "E", 6)
        );

        Graph graph = new Graph(nodes, edges);

        Map<String, Object> result = KruskalAlgorithm.kruskal(graph);

        System.out.println("Kruskal's Algorithm Result:");
        System.out.println("MST edges: " + result.get("mst_edges"));
        System.out.println("Total cost: " + result.get("total_cost"));
        System.out.println("Operations count: " + result.get("operations_count"));
        System.out.println("Execution time (ms): " + result.get("execution_time_ms"));
    }
}