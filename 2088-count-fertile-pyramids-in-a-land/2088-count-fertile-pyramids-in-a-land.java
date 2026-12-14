class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int normalCount = countNormal(grid);

       
        int[][] flipped = new int[m][n];
        for (int r = 0; r < m; r++) {
            flipped[r] = grid[m - 1 - r];
        }
        int inverseCount = countNormal(flipped);

        return normalCount + inverseCount;
    }

    private int countNormal(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;

        for (int c = 0; c < n; c++) {
            dp[m - 1][c] = grid[m - 1][c];
        }

        for (int r = m - 2; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (c > 0 && c < n - 1) {
                        int minSub = Math.min(dp[r + 1][c - 1],
                                     Math.min(dp[r + 1][c], dp[r + 1][c + 1]));
                        dp[r][c] = 1 + minSub;
                    } else {
                        dp[r][c] = 1; 
                    }
                    total += dp[r][c] - 1;
                }
            }
        }

        return total;
    }
}