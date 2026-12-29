class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }
        int size = 1 << n;
        long[] dp = new long[size];
        Arrays.fill(dp, Long.MIN_VALUE / 4);
        dp[0] = 0;
        for (int mask = 0; mask < size; mask++) {
            long current = dp[mask];
            if (current < 0) {
                continue;
            }
            int nextPos = Integer.bitCount(mask) + 1;
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 && (mask & prereq[u]) == prereq[u]) {
                    int nextMask = mask | (1 << u);
                    long candidate = current + (long) score[u] * nextPos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }
        return (int) dp[size - 1];
    }
}