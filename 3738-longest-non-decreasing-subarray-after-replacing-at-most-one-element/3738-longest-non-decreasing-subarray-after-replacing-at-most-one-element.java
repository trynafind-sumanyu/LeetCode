class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int prevLen = 0;
        int maxLen = 1;

        int i = 0;

        while(i < n){
            int j = i;
            while(j < n-1 && nums[j] <= nums[j+1]){
                j++;
            }
            int currLen = j-i+1;
            maxLen = Math.max(Math.min(currLen+1,n),maxLen);

            //Exploring merging of two subarrays;

            /*
                [1,2,6,4,5,1,2]
                       i

                       so we will try to change 6 -> x such tha nums[i-1] == x -> nums[i-2] <= x <= nums[i]
                       so the merge can be done


                [1,2,6,4,5,1,2]
                     i

                     now we will also try to merge in right side
                     such that 6 <= x <= 5 but its is not possible in this case as 6 !< 5 already, hence
                     that's why we will check both the cases
             */

            boolean changeLeft = i >= 2 ? nums[i-2] <= nums[i] : false; // left change
            boolean changeCurr = i >= 1 && i < n-1 ? nums[i-1] <= nums[i+1] : false; //right change

            if(changeLeft || changeCurr){
                maxLen = Math.max(maxLen, prevLen+currLen);
            }

            prevLen = currLen;
            i = j+1;

        }
        return maxLen;
    }
}