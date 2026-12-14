
class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        int count = 0;

        // Normal pyramids: bottom to top

        for (int r = m - 1; r >= 0; r--) {

            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                    continue;
                }

                dp[r][c] = 1;

                if (r + 1 < m &&
                    c - 1 >= 0 &&
                    c + 1 < n) {

                    dp[r][c] = 1 + Math.min(
                        dp[r + 1][c - 1],
                        Math.min(
                            dp[r + 1][c],
                            dp[r + 1][c + 1]
                        )
                    );
                }

                count += dp[r][c] - 1;
            }
        }

        // Inverse pyramids: top to bottom

        for (int r = 0; r < m; r++) {

            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                    continue;
                }

                dp[r][c] = 1;

                if (r - 1 >= 0 &&
                    c - 1 >= 0 &&
                    c + 1 < n) {

                    dp[r][c] = 1 + Math.min(
                        dp[r - 1][c - 1],
                        Math.min(
                            dp[r - 1][c],
                            dp[r - 1][c + 1]
                        )
                    );
                }

                count += dp[r][c] - 1;
            }
        }

        return count;
    }
}
