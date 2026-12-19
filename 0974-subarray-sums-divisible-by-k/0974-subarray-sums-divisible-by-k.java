class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        long sum = 0;
        int res = 0;

        for (int num : nums) {
            sum += num;
            int rem = (int) (((sum % k) + k) % k);
            res += map.getOrDefault(rem, 0);
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }

        return res;
    }
}
