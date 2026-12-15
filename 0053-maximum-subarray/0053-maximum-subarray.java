class Solution {
    public int maxSubArray(int[] nums) {

        int max = Integer.MIN_VALUE;
        int sum = 0;


        for(int i : nums){
            sum += i;
            max = Math.max(sum,max);
            sum = Math.max(sum,0);

        }
        
        return max;
    }
}