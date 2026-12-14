class Solution {
    public int countPyramids(int[][] grid) {
        return countDirected(grid, 1) + countDirected(grid, -1);
    }
    private int countDirected(int[][] grid, int dir) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;

        int startRow = (dir == 1) ? m - 1 : 0;
        int endRow   = (dir == 1) ? -1 : m;

        for (int r = startRow; r != endRow; r -= dir) {
            int nextR = r + dir;
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                    continue;
                }

                if (nextR < 0 || nextR >= m) {
                    dp[r][c] = 1;
                } else {
                    int down      = dp[nextR][c];
                    int downLeft  = (c > 0) ? dp[nextR][c - 1] : 0;
                    int downRight = (c + 1 < n) ? dp[nextR][c + 1] : 0;

                    dp[r][c] = 1 + Math.min(down, Math.min(downLeft, downRight));
                }

                if (dp[r][c] > 1) {
                    total += dp[r][c] - 1;
                }
            }
        }

        return total;
    }
}