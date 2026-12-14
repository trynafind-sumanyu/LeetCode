class Solution {
    public int maxFrequency(int[] nums, int k) {
        //Approach 1 - Binary Search and Prefix Sum

        int n = nums.length;
        Arrays.sort(nums);

        long[] preSum = new long[n];
        preSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            preSum[i] = preSum[i - 1] + nums[i];
        }

        int result = 0;

        for (int target_idx = 0; target_idx < n; target_idx++) {
            result = Math.max(result,bSearch(target_idx,preSum,nums, k));
        }

        return result;
    }

    private int bSearch(int target_idx, long[] preSum, int[] nums, int k){
        int l = 0;
        int r = target_idx;
        int target = nums[target_idx];

        int best_idx = target_idx;

        while(l <= r){
            int mid = l + (r-l)/2;

            long count = target_idx - mid + 1;

            long windowSum = count*target;
            long originalSum = preSum[target_idx] - preSum[mid] + nums[mid];

            int operations = (int)(windowSum - originalSum);

            if(operations > k){
                l = mid+1;
            }
            else {
                best_idx = mid;
                r = mid-1;
            }
        }

        return target_idx - best_idx + 1;
    }


}