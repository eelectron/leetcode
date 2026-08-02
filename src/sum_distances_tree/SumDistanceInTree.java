package sum_distances_tree;

import java.util.*;

public class SumDistanceInTree {
    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        int en = edges.length;

        // create graph
        Map<Integer, List<Integer>> graph = createGraph(edges);

        // create parent graph
        Map<Integer, Integer> parentGraph = createParentGraph(graph);

        // count descendent of nodes
        int[] descendentCounts = getDescendentCounts(graph, n);

        int[] sumDistance = new int[n];

        // find sum distance for root
        sumDistance[0] = findSumDistance(0, graph);

        // find sum distance for other nodes
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(0);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            visited.add(node);

            // find sum distance for this node
            if (node != 0) {
                int parent = parentGraph.get(node);
                int descendentCount = descendentCounts[node];
                sumDistance[node] = sumDistance[parent] - descendentCount + (n - descendentCount);
            }

            // add adjacent node to queue
            List<Integer> adj = graph.getOrDefault(node, new ArrayList<>());
            for (Integer v : adj) {
                if (visited.contains(v) == false) {
                    queue.add(v);
                }
            }
        }
        return sumDistance;
    }

    private Map<Integer, Integer> createParentGraph(Map<Integer, List<Integer>> graph) {
        Map<Integer, Integer> parentGraph = new HashMap<>();
        Set<Integer> seen = new HashSet<>();

        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            seen.add(node);

            // set this node as parent for the adjacent node
            List<Integer> adj = graph.getOrDefault(node, new ArrayList<>());
            for (int v : adj) {
                parentGraph.put(v, node);
                if (seen.contains(v) == false) {
                    queue.add(v);
                }
            }
        }
        return parentGraph;
    }

    Map<Integer, List<Integer>> createGraph(int[][] edges) {
        int en = edges.length;
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < en; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            List<Integer> adjU = graph.get(u);
            if (adjU == null) {
                adjU = new ArrayList<>();
                graph.put(u, adjU);
            }
            adjU.add(v);

            List<Integer> adjV = graph.get(v);
            if (adjV == null) {
                adjV = new ArrayList<>();
                graph.put(v, adjV);
            }
            adjV.add(u);

        }
        return graph;
    }

    private int[] getDescendentCounts(Map<Integer, List<Integer>> graph, int n) {
        int[] counts = new int[n];

        Set<Integer> visited = new HashSet<>();

        getDescendentCounts(0, graph, counts, visited);
        return counts;
    }

    private int getDescendentCounts(int node, Map<Integer, List<Integer>> graph, int[] counts, Set<Integer> visited) {
        if (visited.contains(node)) {
            return 0;
        }

        visited.add(node);

        // count this node
        int count = 1;

        List<Integer> adj = graph.getOrDefault(node, new ArrayList<>());
        for (Integer v : adj) {
            if (visited.contains(v) == false) {
                count += getDescendentCounts(v, graph, counts, visited);
            }
        }

        counts[node] = count;
        return count;
    }

    private int findSumDistance(int node, Map<Integer, List<Integer>> graph) {
        Set<Integer> seen = new HashSet<>();
        return findSumDistance(node, graph, seen, 0);
    }

    private int findSumDistance(int node, Map<Integer, List<Integer>> graph, Set<Integer> seen, int level) {
        if (seen.contains(node)) {
            return 0;
        }

        seen.add(node);

        int sumDistance = level;

        List<Integer> adj = graph.getOrDefault(node, new ArrayList<>());
        for (Integer v : adj) {
            if (seen.contains(v) == false) {
                sumDistance += findSumDistance(v, graph, seen, level + 1);
            }
        }
        return sumDistance;
    }
}