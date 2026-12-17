class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums == null || nums.length == 0){
            return 0;
        }
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        Set<Integer> st = new HashSet<>();


        for(int i : nums){
            max = Math.max(max,i);
            min = Math.min(min,i);
            st.add(i);
        }

        int ans = 0;
        for(int i : st){

            int curr = i;
            if(!st.contains(curr-1)){
                int count = 1;
                while(st.contains(curr+1)){
                    curr++;
                    count++;
                }
                ans = Math.max(ans,count);
            }
        }
        return ans;
        
        
    }
}