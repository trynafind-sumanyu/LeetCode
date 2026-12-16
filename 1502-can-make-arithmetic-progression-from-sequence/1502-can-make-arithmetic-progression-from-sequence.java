class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        sort(arr);
        int d = arr[1]-arr[0];
        for (int i=1;i<arr.length;i++){
            if(arr[i]-arr[i-1]!=d){
                return false;
            }
        }
        return true;
    }
    void sort(int[] nums){
        int n = nums.length;
        for(int i=0;i<n-1;i++){
            boolean swap = false;
            for(int j = i+1;j>0;j--){
                if(nums[j]<nums[j-1]){
                    swap(nums,j,j-1);
                    swap = true;
                }
                if(!swap){
                    break;
                }
            }
        }
    }
    void swap(int[] nums,int first,int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}