package validate_binary_tree;

import java.util.*;



class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        // create graph
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        int[] indegree = new int[n];
        int[] outdegree = new int[n];

        for (int i = 0; i < n; i++) {
            graph.putIfAbsent(i, new HashSet<>());
            Set<Integer> adj = graph.get(i);

            int left = leftChild[i];
            if (left != -1) {
                adj.add(left);
                outdegree[i] += 1;
                indegree[left] += 1;

                // binary tree can not have 2 parent
                if (indegree[left] > 1) {
                    return false;
                }
            }

            int right = rightChild[i];
            if (right != -1) {
                adj.add(right);
                outdegree[i] += 1;
                indegree[right] += 1;

                // binary tree can not have 2 parent
                if (indegree[right] > 1) {
                    return false;
                }
            }

            // binary tree can not have more than 2 children
            if (outdegree[i] > 2) {
                return false;
            }
        }

        // Property of Binary tree
        // root has zero indegree
        // indegree of node <= 1
        // out degree of node <= 2

        // verify these two property

        // We can do this by Kahn's algorithm
        boolean[] seen = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        // get the root
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        // can not have two root
        if (queue.size() != 1) {
            return false;
        }

        int nodesVisited = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            seen[node] = true;
            nodesVisited += 1;

            Set<Integer> neighbors = graph.get(node);
            for (Integer neighbor : neighbors) {
                if (seen[neighbor] == true) {
                    return false;
                }

                indegree[neighbor] -= 1;
                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return nodesVisited == n;
    }
}
