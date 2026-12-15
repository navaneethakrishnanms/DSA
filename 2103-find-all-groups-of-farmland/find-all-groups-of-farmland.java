
import java.util.*;

class Solution {

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        ArrayList<int[]> ans = new ArrayList<>();

        for (int r = 0; r < m; r++) {

            for (int c = 0; c < n; c++) {

                // Skip forest
                if (land[r][c] == 0) {
                    continue;
                }

                // Skip if farmland exists above
                if (r > 0 && land[r - 1][c] == 1) {
                    continue;
                }

                // Skip if farmland exists to the left
                if (c > 0 && land[r][c - 1] == 1) {
                    continue;
                }

                // Current cell is the top-left corner
                int r2 = r;
                int c2 = c;

                // Find the bottom boundary
                while (r2 + 1 < m &&
                       land[r2 + 1][c] == 1) {

                    r2++;
                }

                // Find the right boundary
                while (c2 + 1 < n &&
                       land[r][c2 + 1] == 1) {

                    c2++;
                }

                // Store the rectangle coordinates
                ans.add(new int[]{r, c, r2, c2});
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
