class Solution {
    public int reversePairs(int[] nums) {

        return mergeSortAndCount(nums, 0, nums.length - 1);
    }

    public int mergeSortAndCount(int[] nums, int s, int e) {

        if( s < e){
            int mid = s + (e-s)/2;
            int count = mergeSortAndCount(nums, s, mid) +  mergeSortAndCount(nums, mid + 1, e);
            int j = mid + 1;

            for(int i = s; i <= mid; i++){
                while( j <= e && nums[i] > 2 * (long)nums[j]){
                    j++;
                }
                count += j - mid - 1;
            }
            merge(nums,s,mid,e);
            return count;
        }
        else{
            return 0;
        }

    }

    void merge(int[] nums, int s, int mid, int e) {
        int n1 = (mid - s + 1);
        int n2 = (e - mid);
        int[] L = new int[n1], R = new int[n2];
        for (int i = 0; i < n1; i++) {
            L[i] = nums[s + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = nums[mid + 1 + j];
        }
        int i = 0, j = 0;
        for (int k = s; k <= e; k++) {
            if (j >= n2 || (i < n1 && L[i] <= R[j])) {
                nums[k] = L[i++];
            }
            else {
                nums[k] = R[j++];
            }
        }
    }
}