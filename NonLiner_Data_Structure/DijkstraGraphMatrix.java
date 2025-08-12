package NonLiner_Data_Structure;

import java.util.Arrays;

public class DijkstraGraphMatrix {
    static int[][] adjacencyMatrix;
    static int numVertices;

    public DijkstraGraphMatrix(int numVertices) {
        DijkstraGraphMatrix.numVertices = numVertices;
        adjacencyMatrix = new int[numVertices][numVertices];
    }

    public static void addEdge(int src, int dest, int weight) {
        adjacencyMatrix[src][dest] = weight;
    }

    public static void dijkstra(int start) {
        int[] dist = new int[numVertices];
        boolean[] visited = new boolean[numVertices];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        for (int count = 0; count < numVertices - 1; count++) {
            int u = minDistance(dist, visited);
            visited[u] = true;

            for (int v = 0; v < numVertices; v++) {
                if (!visited[v] && adjacencyMatrix[u][v] != 0 &&
                    dist[u] != Integer.MAX_VALUE &&
                    dist[u] + adjacencyMatrix[u][v] < dist[v]) {
                    dist[v] = dist[u] + adjacencyMatrix[u][v];
                }
            }
        }
        print(dist, start);
    }

    public static int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIndex = -1;
        for (int v = 0; v < numVertices; v++) {
            if (!visited[v] && dist[v] <= min) {
                min = dist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    public static void print(int[] dist, int start) {
        System.out.println("Starting place:" + start);
        for (int i = 0; i < numVertices; i++) {
            System.out.println(i + "-->" + dist[i]);
        }
    }

    public static void main(String[] args) {
        DijkstraGraphMatrix g = new DijkstraGraphMatrix(6);
        addEdge(0, 1, 4);
        addEdge(0, 2, 2);
        addEdge(1, 2, 5);
        addEdge(1, 3, 10);
        addEdge(4, 3, 4);
        addEdge(3, 5, 11);

        dijkstra(0);
    }
}
