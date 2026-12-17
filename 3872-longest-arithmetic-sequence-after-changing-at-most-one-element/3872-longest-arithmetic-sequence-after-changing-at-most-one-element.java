class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;
        int maxLen = 2;

        int i = 2;
        int currLen = 2;
        while (i < n) {
            //case 1 -to check if the element at idx 2 can be a part of prev 2 elements' ap

            if ((long)nums[i - 1] - nums[i - 2] == (long)nums[i] - nums[i - 1]) {
                currLen++;
                i++;
            }
            else {
                currLen = 2;
                i++;
            }
            maxLen = Math.max(maxLen, Math.min(currLen + 1, n));


        }

        //case 2 of merging

        for (i = 1; i + 1 < n; i++) {
            long gap = (long)nums[i + 1] - nums[i - 1];
            long diff = gap/2;
            if ( gap % 2 != 0 ){
                continue;
            }

            if(nums[i-1] + (int)diff == nums[i]){
                continue;
            }
            int leftLen = 1;
            for (int j = i-1; j >= 1 && (long)nums[j]-nums[j-1] == diff; j--) {
                leftLen++;
            }
            int rightLen = 1;
            for (int j = i+1; j < n - 1 && (long)nums[j+1] - nums[j] == diff; j++) {
                rightLen++;
            }

            maxLen = Math.max(maxLen, leftLen + 1 + rightLen);
        }

        return maxLen;
    }
}