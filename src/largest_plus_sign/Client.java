package largest_plus_sign;

public class Client {
    public static void main(String[] args) {
        /**
         * https://leetcode.com/problems/largest-plus-sign/description/?envType=problem-list-v2&envId=dynamic-programming
         * Input: n = 5, mines = [[4,2]]
         * Output: 2
         */

        int n = 2;
        int[][] mines = {{0, 0}};
        Solution sol = new Solution();
        int k = sol.orderOfLargestPlusSign(n, mines);
        System.out.println(k);
    }
}
