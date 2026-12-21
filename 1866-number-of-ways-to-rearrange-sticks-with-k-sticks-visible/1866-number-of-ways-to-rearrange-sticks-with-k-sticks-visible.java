class Solution {
    public int rearrangeSticks(int n, int k) {
        int MOD = 1_000_000_007;
        long[] dp = new long[k + 1];
        dp[0] = 1; // 0 sticks with 0 visible = 1 way

        for (int i = 1; i <= n; i++) {
            // Iterate backwards so dp[j - 1] still holds values from (i - 1)
            for (int j = Math.min(i, k); j >= 1; j--) {
                dp[j] = (dp[j - 1] + (i - 1) * dp[j]) % MOD;
            }
            // With i >= 1 sticks, having 0 visible sticks is impossible
            dp[0] = 0;
        }

        return (int) dp[k];
    }
}
