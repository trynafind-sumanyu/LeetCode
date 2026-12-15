class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> st = new HashSet<>();

        int n = nums.length;
        for(int i = 0;i<n;i++){
            Map<Integer,Integer> map = new HashMap<>();
            for(int j = i+1;j<n;j++){

                int third = -(nums[i] + nums[j]);

                if(!map.isEmpty() && map.containsKey(third)){
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(third);
                    Collections.sort(list);
                    st.add(list);
                }
                else{
                    map.put(nums[j],j);
                }
            }
        }

        List<List<Integer>> ans = new ArrayList<>(st);
        return ans;
    }
}