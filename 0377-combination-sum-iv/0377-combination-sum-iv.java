class Solution {
    Integer[] dp;
    public int combinationSum4(int[] nums, int target) {
        Arrays.sort(nums);
        dp = new Integer[target+1];
        return helper(nums,target);
    }

    private int helper(int[] nums, int target){

        if(target == 0){
            return 1;
        }

        if(dp[target] != null){
            return dp[target];
        }

        int count = 0;

        for(int i = 0;i<nums.length;i++){
            if(nums[i] > target){
                break;
            }
            count += helper(nums,target-nums[i]);
        }
        return dp[target] = count;
    }
}