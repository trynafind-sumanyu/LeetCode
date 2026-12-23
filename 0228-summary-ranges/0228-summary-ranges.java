class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> lst = new ArrayList<>();
        int i = 0;
        while(i < nums.length){
            
            int j = i+1;
            while(j < nums.length && nums[j] == nums[j-1]+1){
                j++;
            }
            StringBuilder sb = new StringBuilder();

            sb.append(nums[i]);
            if( nums[i] != nums[j-1]){
                sb.append("->");
                sb.append(nums[j-1]);
            }   
            lst.add(sb.toString());
            i = j;

        }
        return lst;
    }
}
// StringBuilder sb = new StringBuilder();
// sb.append(s);
// if(nums[i-1] != s){
// sb.append("->");
// sb.append(nums[i-1]);
// }
// lst.add(sb.toString());
// s = nums[i];