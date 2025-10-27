import java.util.*;

public class KruskalAlgorithm {

    static class UnionFind {
        private final Map<String, String> parent = new HashMap<>();
        private final Map<String, Integer> rank = new HashMap<>();

        public UnionFind(List<String> nodes) {
            for (String node : nodes) {
                parent.put(node, node);
                rank.put(node, 0);
            }
        }

        public String find(String node) {
            if (!parent.get(node).equals(node)) {
                parent.put(node, find(parent.get(node)));
            }
            return parent.get(node);
        }

        public boolean union(String a, String b) {
            String rootA = find(a);
            String rootB = find(b);

            if (rootA.equals(rootB)) return false;

            if (rank.get(rootA) > rank.get(rootB)) {
                parent.put(rootB, rootA);
            } else if (rank.get(rootA) < rank.get(rootB)) {
                parent.put(rootA, rootB);
            } else {
                parent.put(rootB, rootA);
                rank.put(rootA, rank.get(rootA) + 1);
            }
            return true;
        }
    }

    public static Map<String, Object> kruskal(Graph graph) {
        List<Edge> edges = new ArrayList<>(graph.edges);
        List<Edge> mstEdges = new ArrayList<>();
        int totalCost = 0;
        int operationsCount = 0;

        long startTime = System.currentTimeMillis();

        edges.sort(Comparator.comparingInt(e -> e.weight));

        UnionFind uf = new UnionFind(graph.nodes);

        for (Edge edge : edges) {
            operationsCount++;
            if (uf.union(edge.from, edge.to)) {
                mstEdges.add(edge);
                totalCost += edge.weight;
            }

            if (mstEdges.size() == graph.nodes.size() - 1) break;
        }

        long endTime = System.currentTimeMillis();
        double execTime = endTime - startTime;

        Map<String, Object> result = new HashMap<>();
        result.put("mst_edges", mstEdges);
        result.put("total_cost", totalCost);
        result.put("operations_count", operationsCount);
        result.put("execution_time_ms", execTime);

        return result;
    }
}