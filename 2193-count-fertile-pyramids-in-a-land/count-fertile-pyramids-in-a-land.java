class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;

        for (int r = 0; r < m; r++) {

            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 1) {

                    count += expand(grid, r, c, 1);

                    count += expand(grid, r, c, -1);
                }
            }
        }

        return count;
    }

    private int expand(int[][] grid,
                       int r, int c, int dir) {

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;
        int k = 1;

        while (r + dir * k >= 0 &&
               r + dir * k < m &&
               c - k >= 0 &&
               c + k < n) {

            boolean valid = true;

            for (int j = c - k; j <= c + k; j++) {

                if (grid[r + dir * k][j] == 0) {

                    valid = false;
                    break;
                }
            }

            if (!valid) {
                break;
            }

            count++;
            k++;
        }

        return count;
    }
}