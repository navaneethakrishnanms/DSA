import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        final int maxMask = 1 << n;
        int[] need = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            need[v] |= (1 << u);
        }

        int[] dp = new int[maxMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < maxMask; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if (((mask >> v) & 1) == 1) {
                    continue;
                }
                if ((mask & need[v]) != need[v]) {
                    continue;
                }
                int nextMask = mask | (1 << v);
                dp[nextMask] = Math.max(dp[nextMask], dp[mask] + pos * score[v]);
            }
        }

        return dp[maxMask - 1];
    }
}
