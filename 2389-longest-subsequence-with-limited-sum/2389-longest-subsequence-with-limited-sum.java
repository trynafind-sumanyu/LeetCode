class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);

        int n = nums.length;
        int m = queries.length;

        for(int i = 1;i<n;i++){
            nums[i] += nums[i-1];
        }
        int[] ans = new int[m];
        for(int i = 0; i < m; i++){
            int target = queries[i];

            int len = bs(nums,target);
            ans[i] = len;
        }
        return ans;
    }

    private int bs(int[] arr, int target) {
    int low = 0, high = arr.length;
    while (low < high) {
        int mid = low + (high - low) / 2;
        if (arr[mid] > target) {
            high = mid; // Look left to find the earliest strictly greater index
        } else {
            low = mid + 1;
        }
    }
    return low;
}
}