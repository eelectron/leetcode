package shortest_cycle;

import java.util.*;

class Solution {
    public int findShortestCycle(int n, int[][] edges) {
        // create graph
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < edges.length; i++) {
            int[] edge = edges[i];
            int u = edge[0];
            int v = edge[1];

            graph.putIfAbsent(u, new ArrayList<>());
            graph.putIfAbsent(v, new ArrayList<>());

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        // for each node run bfs to check shortest length cycle
        int minCycleSize = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int cycleSize = bfs(i, graph, n);
            minCycleSize = Math.min(minCycleSize, cycleSize);
        }

        if (minCycleSize == Integer.MAX_VALUE) {
            return -1;
        }
        return minCycleSize;
    }

    private int bfs(int node, Map<Integer, List<Integer>> graph, int nodes) {
        int[] parent = new int[nodes];
        Arrays.fill(parent, -1);

        boolean[] visited = new boolean[nodes];
        Arrays.fill(visited, false);

        int[] dist = new int[nodes];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[node] = 0;
        Queue<Integer> queue = new LinkedList<>();
        queue.add(node);

        int minCycleSize = Integer.MAX_VALUE;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            visited[u] = true;

            List<Integer> neighbors = graph.getOrDefault(u, new ArrayList<>());
            for (Integer v : neighbors) {
                if (visited[v])
                    continue;

                // this node reached by another path
                if (parent[v] != u && parent[v] != -1) {
                    minCycleSize = Math.min(minCycleSize, dist[u] + dist[v] + 1);
                }

                // relax edge
                if (dist[u] + 1 < dist[v]) {
                    dist[v] = dist[u] + 1;
                    parent[v] = u;
                    queue.add(v);
                }
            }
        }
        return minCycleSize;
    }
}
