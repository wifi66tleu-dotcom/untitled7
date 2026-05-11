import java.util.List;
public class Main {

    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();
        graph.addEdge("A", "B", 1);
        graph.addEdge("A", "C", 4);
        graph.addEdge("B", "E", 2);
        graph.addEdge("B", "D", 1);
        graph.addEdge("C", "D", 2);
        graph.addEdge("D", "E", 3);

        System.out.println("Graph: A -> E");
        System.out.println("Vertices: A, B, C, D, E");
        System.out.println("Edges (directed, weighted):");
        System.out.println("  A->B (1), A->C (4)");
        System.out.println("  B->E (2), B->D (1)");
        System.out.println("  C->D (2)");
        System.out.println("  D->E (3)");
        System.out.println();

        Search<String> bfs = new BreadthFirstSearch<>(graph);
        System.out.println("BFS: A -> E ");
        List<String> bfsPath = bfs.search("A", "E");
        printPath(bfsPath);

        System.out.println("BFS: A -> D");
        List<String> bfsPath2 = bfs.search("A", "D");
        printPath(bfsPath2);

        System.out.println();
        Search<String> dijkstra = new DijkstraSearch<>(graph);

        System.out.println("Dijkstra: A -> E ");
        List<String> dijPath = dijkstra.search("A", "E");
        printPath(dijPath);
        System.out.println("Dijkstra: A -> D");
        List<String> dijPath2 = dijkstra.search("A", "D");
        printPath(dijPath2);
        System.out.println();

        System.out.println("Integer Graph Example");
        WeightedGraph<Integer> intGraph = new WeightedGraph<>();
        intGraph.addUndirectedEdge(1, 2, 5.0);
        intGraph.addUndirectedEdge(1, 3, 10.0);
        intGraph.addUndirectedEdge(2, 4, 3.0);
        intGraph.addUndirectedEdge(3, 4, 1.0);

        System.out.println(" Dijkstra: 1 -> 4");
        Search<Integer> dijInt = new DijkstraSearch<>(intGraph);
        List<Integer> dijIntPath = dijInt.search(1, 4);
        printPath(dijIntPath);
        System.out.println("BFS: 1 -> 4");
        Search<Integer> bfsInt = new BreadthFirstSearch<>(intGraph);
        List<Integer> bfsIntPath = bfsInt.search(1, 4);
        printPath(bfsIntPath);
    }

    private static <V> void printPath(List<V> path) {
        if (path.isEmpty()) {
            System.out.println("  No path found.");
        } else {
            System.out.println("  Path: " + String.join(" -> ",
                    path.stream().map(Object::toString).toArray(String[]::new)));
        }
        System.out.println();
    }
}
