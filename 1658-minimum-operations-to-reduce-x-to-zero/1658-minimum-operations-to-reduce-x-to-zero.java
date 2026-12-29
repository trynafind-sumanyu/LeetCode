class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length;
        long[] sum = new long[n];

        Map<Long, Integer> mp = new HashMap<>();
        mp.put(0l,-1);
        for (int i = 0; i < n; i++) {
            sum[i] = i == 0 ? nums[i] : sum[i - 1] + nums[i];
            mp.put(sum[i],i);
        }

        long target = sum[n-1] - x;
        int max = -1;


        for(int i = 0;i< n;i++){
            if(mp.containsKey(sum[i] - target)){
                max = Math.max(max,i - mp.get(sum[i]-target));
            }
        }
        return max == -1 ? -1 : n-max;
    }
}