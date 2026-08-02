package sum_distances_tree;

import java.util.Arrays;

public class Client {
    public static void main(String[] args) {
        /**
         * n = 6, edges = [[0,1],[0,2],[2,3],[2,4],[2,5]]
         */
        int n = 6;
        int[][] edges = {{0, 1}, {0,2}, {2,3}, {2,4}, {2,5}};
        SumDistanceInTree sumDistanceInTree = new SumDistanceInTree();
        int[] sumDistances = sumDistanceInTree.sumOfDistancesInTree(n, edges);
        System.out.println("Sum Distance In Tree : " + Arrays.toString(sumDistances));
    }
}
