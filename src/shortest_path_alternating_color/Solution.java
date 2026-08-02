package shortest_path_alternating_color;

import java.util.*;

class Solution {
    private final int INFINITY = (int) 1e5;

    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        // create graph
        Map<Integer, List<Node>> graph = new HashMap<>();
        for (int i = 0; i < redEdges.length; i++) {
            int u = redEdges[i][0];
            int v = redEdges[i][1];

            graph.putIfAbsent(u, new ArrayList<>());
            List<Node> adjU = graph.get(u);
            adjU.add(new Node(v, Color.RED));
        }

        for (int i = 0; i < blueEdges.length; i++) {
            int u = blueEdges[i][0];
            int v = blueEdges[i][1];

            graph.putIfAbsent(u, new ArrayList<>());
            List<Node> adjU = graph.get(u);
            adjU.add(new Node(v, Color.BLUE));
        }

        // keep nodes minimum distance
        int[][] dist = new int[2][n];

        // intially all nodes are not connected
        Arrays.fill(dist[0], INFINITY);
        Arrays.fill(dist[1], INFINITY);

        // dist of node 0 from 0 is 0
        int source = 0;
        dist[Color.BLUE.getValue()][source] = 0;
        dist[Color.RED.getValue()][source] = 0;


        // perform BFS from source node 0
        // we are assuming source node to be red and blue both
        Queue<Node> queue = new LinkedList<>();
        queue.add(new Node(source, Color.RED));
        queue.add(new Node(source, Color.BLUE));

        while (!queue.isEmpty()) {
            Node node = queue.poll();

            // relax adjacent node of different color
            List<Node> neighbors = graph.getOrDefault(node.val, new ArrayList<>());
            for (Node neighbor : neighbors) {
                if(neighbor.color == node.color) continue;

                if(dist[node.color.getValue()][node.val] + 1 < dist[neighbor.color.getValue()][neighbor.val]) {
                    dist[neighbor.color.getValue()][neighbor.val] =  dist[node.color.getValue()][node.val] + 1;
                    queue.add(neighbor);
                }
            }
        }

        int[]  res = new int[n];
        Arrays.fill(res, -1);

        for(int i = 0; i < dist[0].length; i++) {
            int minDist = Math.min(dist[0][i], dist[1][i]);
            if(minDist != INFINITY) {
                res[i] = minDist;
            }
        }
        return res;
    }
}

class Node {
    int val;
    Color color;

    Node(int val, Color color) {
        this.val = val;
        this.color = color;
    }
}

enum Color {
    BLUE(0), RED(1);

    private final int value;

    Color(int v) {
        value = v;
    }

    public int getValue() {
        return value;
    }

    public static Color fromValue(int value) {
        for (Color c : values()) {
            if (c.value == value) {
                return c;
            }
        }
        throw new IllegalArgumentException("Invalid value: " + value);
    }
}
