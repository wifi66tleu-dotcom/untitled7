import java.util.HashMap;
import java.util.Map;
import java.util.Set;
public class WeightedGraph<V> {
    private Map<V, Vertex<V>> vertices;
    public WeightedGraph() {
        this.vertices = new HashMap<>();
    }
    public Vertex<V> addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
        return vertices.get(data);
    }
    public void addEdge(V sourceData, V destData, double weight) {
        Vertex<V> source = addVertex(sourceData);
        Vertex<V> dest   = addVertex(destData);
        source.addAdjacentVertex(dest, weight);
    }
    public void addUndirectedEdge(V sourceData, V destData, double weight) {
        addEdge(sourceData, destData, weight);
        addEdge(destData, sourceData, weight);
    }
    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }
    public Set<V> getVertexKeys() {
        return vertices.keySet();
    }

    public Map<V, Vertex<V>> getVertices() {
        return vertices;
    }
}
