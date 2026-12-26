class Solution {
    public int findValueOfPartition(int[] nums) {
        Arrays.sort(nums);

        int[] diff = new int[nums.length-1];

        for(int i = 0;i<nums.length-1;i++){
            diff[i] = nums[i+1]-nums[i];
        }

        int min = nums[nums.length-1];

        for(int i : diff){
            min = Math.min(min,i);
        }
        return min;
    }
}