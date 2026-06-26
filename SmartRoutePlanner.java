package PROJECT3;

import java.util.*;

public class SmartRoutePlanner {

    private int vertices;
    private int[][] graph;
    private String[] cities;

    public SmartRoutePlanner(int vertices) {
        this.vertices = vertices;
        graph = new int[vertices][vertices];
        cities = new String[vertices];

        for (int i = 0; i < vertices; i++) {
            Arrays.fill(graph[i], Integer.MAX_VALUE);
            graph[i][i] = 0;
        }
    }

    public void setCity(int index, String name) {
        cities[index] = name;
    }

    public void addRoad(int source, int destination, int distance) {
        graph[source][destination] = distance;
        graph[destination][source] = distance;
    }

    // BFS Traversal
    public void bfs(int start) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.println("\nBFS Traversal:");

        while (!queue.isEmpty()) {
            int city = queue.poll();
            System.out.print(cities[city] + " ");

            for (int i = 0; i < vertices; i++) {
                if (graph[city][i] != Integer.MAX_VALUE
                        && !visited[i]
                        && city != i) {

                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
        System.out.println();
    }

    // DFS Traversal
    public void dfs(int start) {
        boolean[] visited = new boolean[vertices];

        System.out.println("\nDFS Traversal:");
        dfsUtil(start, visited);

        System.out.println();
    }

    private void dfsUtil(int city, boolean[] visited) {

        visited[city] = true;
        System.out.print(cities[city] + " ");

        for (int i = 0; i < vertices; i++) {

            if (graph[city][i] != Integer.MAX_VALUE
                    && !visited[i]
                    && city != i) {

                dfsUtil(i, visited);
            }
        }
    }

    // Dijkstra Algorithm
    public void dijkstra(int source) {

        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];

        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[source] = 0;

        for (int count = 0; count < vertices - 1; count++) {

            int u = minDistance(distance, visited);

            visited[u] = true;

            for (int v = 0; v < vertices; v++) {

                if (!visited[v]
                        && graph[u][v] != Integer.MAX_VALUE
                        && distance[u] != Integer.MAX_VALUE
                        && distance[u] + graph[u][v] < distance[v]) {

                    distance[v] = distance[u] + graph[u][v];
                }
            }
        }

        System.out.println("\nShortest Distances from " + cities[source]);

        for (int i = 0; i < vertices; i++) {
            System.out.println(cities[source] + " -> " + cities[i] + " = " + distance[i] + " km");
        }
    }

    private int minDistance(int[] distance, boolean[] visited) {

        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < vertices; i++) {

            if (!visited[i]
                    && distance[i] <= min) {

                min = distance[i];
                minIndex = i;
            }
        }

        return minIndex;
    }

    // Floyd Warshall
    public void floydWarshall() {

        int[][] dist = new int[vertices][vertices];

        for (int i = 0; i < vertices; i++) {
            dist[i] = graph[i].clone();
        }

        for (int k = 0; k < vertices; k++) {

            for (int i = 0; i < vertices; i++) {

                for (int j = 0; j < vertices; j++) {

                    if (dist[i][k] != Integer.MAX_VALUE
                            && dist[k][j] != Integer.MAX_VALUE
                            && dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        System.out.println("\nAll-Pairs Shortest Path Matrix");

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                if (dist[i][j] == Integer.MAX_VALUE)
                    System.out.print("INF\t");
                else
                    System.out.print(dist[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Display Graph
    public void displayRoads() {

        System.out.println("\nRoad Network:");

        for (int i = 0; i < vertices; i++) {

            System.out.print(cities[i] + " -> ");

            for (int j = 0; j < vertices; j++) {

                if (graph[i][j] != Integer.MAX_VALUE
                        && i != j) {

                    System.out.print(cities[j] + "(" + graph[i][j] + "km) ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SmartRoutePlanner planner = new SmartRoutePlanner(6);

        planner.setCity(0, "Hyderabad");
        planner.setCity(1, "Bangalore");
        planner.setCity(2, "Chennai");
        planner.setCity(3, "Mumbai");
        planner.setCity(4, "Pune");
        planner.setCity(5, "Delhi");

        planner.addRoad(0, 1, 570);
        planner.addRoad(0, 2, 630);
        planner.addRoad(1, 2, 350);
        planner.addRoad(1, 4, 840);
        planner.addRoad(4, 3, 150);
        planner.addRoad(3, 5, 1400);
        planner.addRoad(2, 5, 2200);

        while (true) {

            System.out.println("\n===== SMART ROUTE PLANNER =====");
            System.out.println("1. Display Road Network");
            System.out.println("2. BFS Traversal");
            System.out.println("3. DFS Traversal");
            System.out.println("4. Dijkstra Shortest Path");
            System.out.println("5. Floyd Warshall");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    planner.displayRoads();
                    break;

                case 2:
                    planner.bfs(0);
                    break;

                case 3:
                    planner.dfs(0);
                    break;

                case 4:
                    planner.dijkstra(0);
                    break;

                case 5:
                    planner.floydWarshall();
                    break;

                case 6:
                    System.out.println("Thank You");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}