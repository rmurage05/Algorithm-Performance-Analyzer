import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Arrays;

// Helper class to store (distance, vertex) pairs for the Priority Queue
class Pair {
    int distance;
    int vertex;

    public Pair(int distance, int vertex) {
        this.distance = distance;
        this.vertex = vertex;
    }
}

public class Dijkstra {
    
    /**
     * Optimized Dijkstra's algorithm using a Priority Queue.
     * Complexity: O((V + E) log V).
     */
    public static int[] dijkstra(int[][] graph, int start) {
        int vertices = graph.length;
        int[] distances = new int[vertices];
        Arrays.fill(distances, Integer.MAX_VALUE); // Initialize distances to infinity
        distances[start] = 0;

        // Priority Queue stores (distance, vertex) pairs, ordered by distance
        PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingInt(p -> p.distance));
        pq.add(new Pair(0, start));

        while (!pq.isEmpty()) {
            Pair currentPair = pq.poll();
            int u = currentPair.vertex;
            int dist_u = currentPair.distance;

            // Optimization: Skip if we found a shorter path already
            if (dist_u > distances[u]) {
                continue;
            }

            // Iterate over all neighbors (v)
            for (int v = 0; v < vertices; v++) {
                int edgeWeight = graph[u][v];
                if (edgeWeight != 0) { // Assuming 0 means no edge
                    
                    int newDistance = distances[u] + edgeWeight;
                    
                    // Relaxation step
                    if (newDistance < distances[v]) {
                        distances[v] = newDistance;
                        pq.add(new Pair(newDistance, v));
                    }
                }
            }
        }
        
        return distances; 
    }
}