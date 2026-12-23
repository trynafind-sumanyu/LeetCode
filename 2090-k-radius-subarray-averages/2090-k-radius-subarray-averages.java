class Solution {
    public int[] getAverages(int[] nums, int k) {
        
        int n =nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans,-1);
        int j = 2*k ;
        int len = 2*k + 1;

        if(j >= n){
            return ans;
        }

        long sum = 0;

        for(int i = 0;i<j;i++){
            sum += nums[i];
        }

        int i = 0;

        while (j < n) {
            sum += nums[j];
            ans[i + k] = (int) (sum / len);
            sum -= nums[i];
            i++;
            j++;
        }
        return ans;
    }
}