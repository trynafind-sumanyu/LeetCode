class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;

        long[] preSum = new long[n];
        preSum[0] = nums[0];

        int ans = 0;
        for(int i = 1;i< n ;i++){
            preSum[i] = nums[i]+preSum[i-1];
        }
        for(int i : nums){
            if(i == k){
                ans++;
            }
        }

        for(int i= 0;i<n;i++){
            for(int j = i+1;j<n;j++){
                if(preSum[j] - preSum[i] + nums[i] == k){
                    ans++;
                }
            }
        }
        return ans;
    }
}