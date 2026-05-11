import java.util.*;
public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(WeightedGraph<V> graph) {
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
        Map<Vertex<V>, Vertex<V>> predecessor = new HashMap<>();
        Queue<Vertex<V>> queue = new LinkedList<>();
        Set<Vertex<V>> visited = new HashSet<>();

        queue.add(startVertex);
        visited.add(startVertex);
        predecessor.put(startVertex, null);

        while (!queue.isEmpty()) {
            Vertex<V> current = queue.poll();

            if (current == destVertex) {
                return buildPath(predecessor, startVertex, destVertex);
            }

            for (Vertex<V> neighbor : current.getAdjacentVertices().keySet()) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    predecessor.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
        return Collections.emptyList();
    }
    private List<V> buildPath(Map<Vertex<V>, Vertex<V>> predecessor,
                              Vertex<V> start, Vertex<V> dest) {
        LinkedList<V> path = new LinkedList<>();
        Vertex<V> current = dest;

        while (current != null) {
            path.addFirst(current.getData());
            current = predecessor.get(current);
        }

        return path;
    }
}
