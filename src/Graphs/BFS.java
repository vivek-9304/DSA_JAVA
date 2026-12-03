package Graphs;

import java.util.*;

public class BFS {
    static ArrayList<ArrayList<Integer>> adj;
    static boolean[] visited;

    static void bfs(int start) {
        Queue<Integer> que = new LinkedList<>();
        visited[start] = true;
        que.add(start);
        while (!que.isEmpty()) {
            int node = que.poll();
            System.out.print(node + " - ");
            for (int neighbour : adj.get(node)) {
                if (!visited[neighbour]) {
                    que.add(neighbour);
                    visited[neighbour] = true;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter vertices: ");
        int v = sc.nextInt();
        System.out.println("Enter edges: ");
        int e = sc.nextInt();
        adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        System.out.println("Enter edges value");
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int w = sc.nextInt();
            adj.get(u).add(w);
            adj.get(w).add(u);
        }
        System.out.println("Enter starting node: ");
        int start = sc.nextInt();
        visited = new boolean[v];
        bfs(start);
    }
}
