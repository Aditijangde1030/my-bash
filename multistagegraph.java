import java.util.Arrays;

public class MultistageGraph {

    // Infinity value to represent no edge between vertices
    private static final int INF = Integer.MAX_VALUE;

    /**
     * Finds the shortest path cost from source (0) to destination (V-1)
     * @param graph The adjacency matrix representing the multistage graph
     * @param stages Number of stages in the graph
     * @param vertices Number of vertices in the graph
     */
    public static void findShortestPath(int[][] graph, int stages, int vertices) {
        // cost[i] will store the shortest distance from vertex i to the destination
        int[] cost = new int[vertices];
        
        // path[i] will store the next vertex to take from vertex i
        int[] path = new int[vertices];

        // The destination vertex has a cost of 0 to reach itself
        cost[vertices - 1] = 0;
        path[vertices - 1] = vertices - 1;

        // Traverse vertices from right to left (excluding the destination)
        for (int i = vertices - 2; i >= 0; i--) {
            int minCost = INF;
            int nextVertex = -1;

            // Check all possible outgoing edges from vertex i
            for (int j = i + 1; j < vertices; j++) {
                // If an edge exists and the path through j doesn't overflow INF
                if (graph[i][j] != INF && cost[j] != INF) {
                    if (graph[i][j] + cost[j] < minCost) {
                        minCost = graph[i][j] + cost[j];
                        nextVertex = j;
                    }
                }
            }

            cost[i] = minCost;
            path[i] = nextVertex;
        }

        // Reconstruct and print the optimal path
        System.out.println("Minimum cost to reach destination: " + cost[0]);
        System.out.print("Shortest Path taken: ");
        
        int current = 0;
        System.out.print(current);
        while (current != vertices - 1) {
            current = path[current];
            System.out.print(" -> " + current);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Number of vertices in our sample graph
        int vertices = 8;
        int stages = 4;

        // Representing the graph using an Adjacency Matrix
        // INF means there is no direct edge between those two vertices
        int[][] graph = new int[vertices][vertices];
        for (int[] row : graph) {
            Arrays.fill(row, INF);
        }

        // Constructing a sample 4-stage graph
        // Stage 1 to Stage 2
        graph[0][1] = 2;
        graph[0][2] = 1;
        graph[0][3] = 3;

        // Stage 2 to Stage 3
        graph[1][4] = 7;
        graph[1][5] = 2;
        graph[2][4] = 6;
        graph[2][5] = 4;
        graph[3][5] = 5;
        graph[3][6] = 1;

        // Stage 3 to Stage 4 (Destination)
        graph[4][7] = 3;
        graph[5][7] = 5;
        graph[6][7] = 4;

        // Execute the function
        findShortestPath(graph, stages, vertices);
    }
}