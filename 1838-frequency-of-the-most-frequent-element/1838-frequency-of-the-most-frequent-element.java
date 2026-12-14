class Solution {
    public int maxFrequency(int[] nums, int k) {
        //Approch 2- Sliding Window

        Arrays.sort(nums);

        int l = 0;
        int result = 0;
        long currentSum = 0;
        for(int r = 0;r<nums.length;r++){
            currentSum += nums[r];
            int target = nums[r];

            long windowSum = (long)(r-l+1)*target;

            long opr = windowSum - currentSum;

            while(opr > k){ //Shrink the window

                currentSum -= nums[l];
                l++;
                opr = (long)(r-l+1)*target - currentSum;
            }

            result = Math.max(result,r-l+1);
        }

        return result;
    }
}