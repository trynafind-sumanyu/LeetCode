class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int n = nums.length;

        int sum = Arrays.stream(nums).sum();

        int max = KA(nums,true);
        int min = KA(nums,false);

        int circMax = sum - min;

        return max > 0 ? Math.max(max, circMax) : max;
    }

    public int KA(int[] nums,boolean max) {
        int n = nums.length;

        int sum = nums[0];
        int m = sum;

        for (int i = 1; i < n; i++) {
            sum = max ? Math.max(sum + nums[i], nums[i]) : Math.min(sum + nums[i], nums[i]);
            m = max ? Math.max(m, sum) : Math.min(sum, m);
        }
        return m;
    }
}
