class Solution {
    int[] dp;
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] inDeg = new int[n];
        dp = new int[(1<<n)];
        Arrays.fill(dp,-1);
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for (int[] edge : edges) {
            inDeg[edge[1]]++;
            adj.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
        }

        return solve(0, 1, n, adj, inDeg, score);

    }

    private int solve(int mask, int position, int n, Map<Integer, List<Integer>> adj, int[] inDeg, int[] score) {

        if (mask == (1 << n) - 1) {
            return 0;
        }

        if(dp[mask] != -1){
            return dp[mask];
        }

        int max = 0;

        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0) {
                continue;
            }

            if (inDeg[i] != 0) {
                continue;
            }

            for (int child : adj.getOrDefault(i, Collections.emptyList())) {
                inDeg[child]--;
            }
            max = Math.max(max, (score[i] * position) + solve(mask | (1 << i), position + 1, n, adj, inDeg, score));
            for (int child : adj.getOrDefault(i, Collections.emptyList())) {
                inDeg[child]++;
            }

        }
        return dp[mask] = max;
    }
}