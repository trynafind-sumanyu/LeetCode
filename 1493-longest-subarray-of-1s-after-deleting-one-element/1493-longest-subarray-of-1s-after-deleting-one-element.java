class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;


        int maxLen = 0;

        boolean zero = false;

        int i = 0;
        int countZero = 0;
        for(int j = 0; j < n; j++){ // we can have only 1 zero in the window so we keepthe counter of zeroes we encounter
            if(nums[j] == 0){
                zero = true;
                countZero++;
            }

            while(countZero > 1){ // as soon as the counter increases than 1 we will decrease the counter hence shrink the window
                if(nums[i] == 0) {
                    countZero--;
                }
                i++;
            }
            maxLen = Math.max(maxLen,j-i);
        }

        return zero ? maxLen : n-1;
    }
}