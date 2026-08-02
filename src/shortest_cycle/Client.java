package shortest_cycle;

public class Client {
    public static void main(String[] args) {
        /**
         * n = 10
         * [[4,5],[1,6],[6,4],[5,3],[3,6],[0,2],[5,8],[0,6],[3,0],[6,8],[2,8],[1,2],[9,4]]
         */

        int n = 10;
        int[][] edges = {{4, 5}, {1, 6}, {6, 4}, {5, 3}, {3, 6}, {0, 2}, {5, 8}, {0, 6}, {3, 0}, {6, 8}, {2, 8}, {1, 2}, {9, 4}};
        Solution solution = new Solution();
        int size = solution.findShortestCycle(n, edges);
        System.out.println(size);
    }
}
