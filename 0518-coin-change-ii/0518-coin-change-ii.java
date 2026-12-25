class Solution {
    int[][] dp;

    public int change(int amount, int[] coins) {

        dp = new int[coins.length+1][amount+1];

        for(int[] a : dp){
            Arrays.fill(a,-1);
        }
   
        return helper(0,amount, coins);

    }

    private int helper(int idx, int amount, int[] coins){
        if(amount == 0){
            return 1;
        }

        if(idx == coins.length){
            return 0;
        }

        if(dp[idx][amount]!=-1){
            return dp[idx][amount];
        }

        if(coins[idx] > amount){
            return dp[idx][amount] = helper(idx+1,amount,coins);
        }

        int take = helper(idx,amount-coins[idx],coins);
        int skip = helper(idx+1,amount,coins);

        return dp[idx][amount] = skip+take;
    }
}