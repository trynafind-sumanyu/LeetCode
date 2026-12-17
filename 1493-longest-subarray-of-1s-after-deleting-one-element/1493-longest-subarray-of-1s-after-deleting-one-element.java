class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;


        int maxLen = 0;

        int last_zero_idx = -1;
        int i = 0;
        for(int j = 0; j < n; j++){
            if(nums[j] == 0){
                i = last_zero_idx+1;
                last_zero_idx = j;
            }
            maxLen = Math.max(maxLen,j-i);
        }

        return maxLen;
    }
}