class Solution {
    public int reductionOperations(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int j = n - 1;
        int count = 0;

        while (j > 0) {
            int largest = nums[j];
            // Skip all occurrences of largest
            while (j >= 0 && nums[j] == largest) {
                j--;
            }
            if (j == -1) {
                return count;
            }
            // Now j is actually at secondLargest, so n - 1 - j is exact!
            count += n - 1 - j;
        }
        return count;
    }
}
