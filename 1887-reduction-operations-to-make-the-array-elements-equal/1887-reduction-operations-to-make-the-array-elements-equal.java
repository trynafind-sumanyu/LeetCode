class Solution {
    public int reductionOperations(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        int j = n-1;
        int count = 0;
        while (j > 0) {
            // Move j to the first occurrence of the current largest value
            while (j > 0 && nums[j - 1] == nums[j]) {
                j--;
            }
            
            // If all remaining elements down to index 0 are equal, we are done
            if (j == 0) {
                break;
            }
            
            // Every element from j to n-1 needs 1 step down to the next distinct value
            count += n - j;
            
            // Move to the next smaller element
            j--;
        }
        return count;


    }
}