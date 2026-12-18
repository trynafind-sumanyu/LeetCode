class Solution {
    
    long[] memo = new long[1001];
    
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] preSumArr = new long[n];
        long[] preSumCost = new long[n];
        Arrays.fill(memo,-1);

        preSumArr[0] = nums[0];
        preSumCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            preSumArr[i] = preSumArr[i - 1] + nums[i];
            preSumCost[i] = preSumCost[i - 1] + cost[i];
        }

        return solve(0, k, preSumArr, preSumCost, n);
    }

    private long solve(int idx, int k, long[] preArr, long[] preCost, int n) {

        if(idx == n){
            return 0;
        }

        if(memo[idx] != -1){
            return memo[idx];
        }
        
        long best = Long.MAX_VALUE;

        long costBefore_idx = idx > 0 ? preCost[idx - 1] : 0;
        long remainingCostSum = preCost[n - 1] - costBefore_idx; // sum of [l...n-1]

        for (int r = idx; r < n; r++) {
            long currSubArrCostSum = preCost[r] - costBefore_idx; // [l...r] sum of cost

            // current subarray = X+Y
            long curSubArrCost = (preArr[r] * currSubArrCostSum) + (k * remainingCostSum);

            best = Math.min(best, curSubArrCost + solve(r+1, k , preArr, preCost, n));
        }

        return memo[idx] = best;
    }
}