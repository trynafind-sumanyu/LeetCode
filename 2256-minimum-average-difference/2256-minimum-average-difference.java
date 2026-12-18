class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;

        for(int i : nums){
            totalSum += i;
        }

        long leftSum = 0;

        long diff = Long.MAX_VALUE;
        int bestIdx = 0;
        for(int i = 0;i<n;i++){
            leftSum += nums[i];

            long rightSum = totalSum - leftSum;

            int len1 = i+1;
            int len2 = n - len1;

            long avgSum = len2 > 0 ? Math.abs(leftSum/len1 - rightSum/len2) : leftSum/len1;

            if(avgSum < diff){
                diff = avgSum;
                bestIdx = i;
            }
        }

        return bestIdx;
    }
}