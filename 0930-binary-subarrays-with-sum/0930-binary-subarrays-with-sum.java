class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        
        int sum = 0;
        int ans = 0;
        Map<Integer,Integer> mp = new HashMap<>();
        mp.put(0,1);
        for(int i : nums){
            sum += i;

            if(mp.containsKey(sum - goal)){
                ans += mp.get(sum-goal);
            }
            mp.put(sum,mp.getOrDefault(sum,0)+1);
        }
        return ans;
    }
}