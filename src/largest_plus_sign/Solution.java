package largest_plus_sign;

import java.util.Arrays;

public class Solution {
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        if (n == 0) {
            return 0;
        }

        // create grid
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(grid[i], 1);
        }

        // fill 0 for mines
        for (int[] row : mines) {
            grid[row[0]][row[1]] = 0;
        }

        // find longest 1 from left and up for each cell
        Node[][] nodes = new Node[n][n];

        // base case :
        if (grid[0][0] == 1) {
            nodes[0][0] = new Node(1, 1, 0, 0);
        } else {
            nodes[0][0] = new Node(0, 0, 0, 0);
        }

        // top row
        for (int j = 1; j < n; j++) {
            if (grid[0][j] == 1) {
                nodes[0][j] = new Node(1 + nodes[0][j - 1].left, 1, 0, 0);
            } else {
                nodes[0][j] = new Node(0, 0, 0, 0);
            }
        }

        // left column
        for (int i = 1; i < n; i++) {
            if (grid[i][0] == 1) {
                nodes[i][0] = new Node(1, 1 + nodes[i - 1][0].up, 0, 0);
            } else {
                nodes[i][0] = new Node(0, 0, 0, 0);
            }
        }

        // sweep from left to right and top to bottom
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < n; j++) {
                if (grid[i][j] == 1) {
                    nodes[i][j] = new Node(1 + nodes[i][j - 1].left, 1 + nodes[i - 1][j].up, 0, 0);
                } else {
                    nodes[i][j] = new Node(0, 0, 0, 0);
                }
            }
        }

        // base case :
        if (grid[n - 1][n - 1] == 1) {
            nodes[n - 1][n - 1].right = 1;
            nodes[n - 1][n - 1].below = 1;
        } else {
            nodes[n - 1][n - 1].right = 0;
            nodes[n - 1][n - 1].below = 0;
        }

        // bottom row
        for (int j = n - 2; j >= 0; j--) {
            if (grid[n - 1][j] == 1) {
                nodes[n - 1][j].right = 1 + nodes[n - 1][j + 1].right;
                nodes[n - 1][j].below = 1;
            } else {
                nodes[n - 1][j].right = 0;
                nodes[n - 1][j].below = 0;
            }
        }

        // right column
        for (int i = n - 2; i >= 0; i--) {
            if (grid[i][n - 1] == 1) {
                nodes[i][n - 1].below = 1 + nodes[i + 1][n - 1].below;
                nodes[i][n - 1].right = 1;
            } else {
                nodes[i][n - 1].below = 0;
                nodes[i][n - 1].right = 0;
            }
        }

        // sweep from right to left and bottom to top
        int k = 0;
        for (int i = n - 2; i >= 0; i--) {
            for (int j = n - 2; j >= 0; j--) {
                if (grid[i][j] == 1) {
                    nodes[i][j].right = 1 + nodes[i][j + 1].right;
                    nodes[i][j].below = 1 + nodes[i + 1][j].below;
                }
                else {
                    nodes[i][j].right = 0;
                    nodes[i][j].below = 0;
                }
            }
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1) {
                    int min = Integer.MAX_VALUE;
                    min = Math.min(min, nodes[i][j].right);
                    min = Math.min(min, nodes[i][j].left);
                    min = Math.min(min, nodes[i][j].up);
                    min = Math.min(min, nodes[i][j].below);
                    k = Math.max(k, min);
                }
            }
        }
        return k;
    }
}

class Node {
    int left;
    int up;
    int right;
    int below;

    Node(int left, int up, int right, int below) {
        this.left = left;
        this.up = up;
        this.right = right;
        this.below = below;
    }

    Node() {
    }
}