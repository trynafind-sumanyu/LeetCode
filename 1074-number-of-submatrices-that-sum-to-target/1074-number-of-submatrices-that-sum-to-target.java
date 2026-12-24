class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] preSumRows = new int[m][n];

        for (int i = 0; i < m; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                sum += matrix[i][j];
                preSumRows[i][j] = sum;
            }
        }

        int ans = 0;

        for (int startCol = 0; startCol < n; startCol++) {
            for (int j = startCol; j < n; j++) {

                int[] nums = new int[m];

                for (int i = 0; i < m; i++) {
                    nums[i] = startCol == 0 ? preSumRows[i][j] : preSumRows[i][j] - preSumRows[i][startCol - 1];
                }

                ans += subarraySum(nums, target);
            }
        }
        return ans;
    }

    private int subarraySum(int[] nums, int k) {

        Map<Integer, Integer> mp = new HashMap<>();

        int sum = 0;
        int ans = 0;

        mp.put(0, 1);

        for (int i : nums) {
            sum += i;
            if (mp.containsKey(sum - k)) {
                ans += mp.get(sum - k);
            }
            mp.put(sum, mp.getOrDefault(sum, 0) + 1);
        }
        return ans;
    }
}