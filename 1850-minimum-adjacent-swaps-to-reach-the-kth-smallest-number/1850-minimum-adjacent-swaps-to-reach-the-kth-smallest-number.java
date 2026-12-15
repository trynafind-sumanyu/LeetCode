class Solution {
    public int getMinSwaps(String num, int k) {
        int[] nums = new int[num.length()];

        int[] nums2 = new int[num.length()];

        for(int i = 0; i < num.length(); i++) {
            nums[i] = num.charAt(i) - '0';
            nums2[i] = num.charAt(i) - '0';
        }

        while(k-- > 0){
            nextPermutation(nums);
        }

        int swaps = 0;

        for(int i = 0; i < nums.length; i++){

            if(nums[i] != nums2[i]){
                int j = i+1;

                while( j < nums.length && nums2[j] != nums[i]){
                    j++;
                }

                while(j > i){
                    swaps++;
                    swap(nums2,j,j-1);
                    j--;
                }
            }


        }



        return swaps;

    }

    public void nextPermutation(int[] nums) {
        int n = nums.length;

        int idx =-1;

        for(int i = n-2;i>=0;i--){ //finding the dip point where the increment from end of the array break - to get the number which is needed to be swapped to get the next bigger number
            if(nums[i] < nums[i+1]){
                idx = i;
                break;
            }
        }

        if(idx == -1){ //if no such dip point is found we got the biggest permutation and we will simply reverse it to make it the smallest and return it
            rev(nums,0,n-1);
            return;
        }

        for(int i = n-1;i>=0;i--){
            if(nums[i] > nums[idx]){ //after getting the dip point we will simply iterate from back of the array as it is in increment order and find the first smallest possible bigger number than the dip point
                swap(nums,i,idx); // swap that number with the dip point as now all the permtation will be bigger than the given one
                rev(nums,idx+1,n-1); //but to generate the just next permution we will sort the array after the dip point making it the smallest possible permuatation after swapping and for that as we already had the array in increment nature after dip point we will simply reverse it
                return;
            }
        }

        return;
    }

    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void rev(int[] nums, int s, int e){

        while(s <= e){
            swap(nums,s,e);
            s++;
            e--;
        }
    }
}