class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int j = i + 1;
            int k = n - 1;
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];

                if (sum == 0) {
                    ans.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    while (k > j && nums[k - 1] == nums[k]) {
                        k--;
                    }
                    while (j < k && nums[j + 1] == nums[j]) {
                        j++;
                    }
                    // Move past the current elements to avoid an infinite loop
                    j++;
                    k--;
                }

                else if (sum > 0) {
                    k--;
                } else if (sum < 0) {
                    j++;
                }
            }

            while (i < n - 1 && nums[i] == nums[i + 1]) {
                i++;
            }
        }
        return ans;

    }
}