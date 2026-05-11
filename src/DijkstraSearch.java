import java.util.*;
public class DijkstraSearch<V> extends Search<V> {
    public DijkstraSearch(WeightedGraph<V> graph) {
        super(graph);
    }

    @Override
    public List<V> search(V start, V dest) {
        Vertex<V> startVertex = graph.getVertex(start);
        Vertex<V> destVertex  = graph.getVertex(dest);

        if (startVertex == null || destVertex == null) {
            System.out.println("Start or destination vertex not found in graph.");
            return Collections.emptyList();
        }
        Map<Vertex<V>, Double> dist = new HashMap<>();
        Map<Vertex<V>, Vertex<V>> predecessor = new HashMap<>();
        for (Vertex<V> v : graph.getVertices().values()) {
            dist.put(v, Double.MAX_VALUE);
        }
        dist.put(startVertex, 0.0);
        predecessor.put(startVertex, null);

        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(
                Comparator.comparingDouble(v -> dist.getOrDefault(v, Double.MAX_VALUE))
        );
        pq.add(startVertex);

        Set<Vertex<V>> settled = new HashSet<>();

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();

            if (settled.contains(current)) continue;
            settled.add(current);

            if (current == destVertex) break;

            double currentDist = dist.get(current);

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double edgeWeight  = entry.getValue();

                if (settled.contains(neighbor)) continue;

                double newDist = currentDist + edgeWeight;
                if (newDist < dist.get(neighbor)) {
                    dist.put(neighbor, newDist);
                    predecessor.put(neighbor, current);
                    pq.add(neighbor);
                }
            }
        }
        if (!predecessor.containsKey(destVertex) && destVertex != startVertex) {
            return Collections.emptyList();
        }

        return buildPath(predecessor, startVertex, destVertex, dist.get(destVertex));
    }
    private List<V> buildPath(Map<Vertex<V>, Vertex<V>> predecessor,
                              Vertex<V> start, Vertex<V> dest,
                              double totalCost) {
        LinkedList<V> path = new LinkedList<>();
        Vertex<V> current = dest;

        while (current != null) {
            path.addFirst(current.getData());
            current = predecessor.get(current);
        }

        System.out.printf(" Total cost (Dijkstra): %.2f%n", totalCost);
        return path;
    }
}