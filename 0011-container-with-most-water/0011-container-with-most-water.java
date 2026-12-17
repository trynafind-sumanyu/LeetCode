class Solution {
    public int maxArea(int[] height) {
        int n = height.length;

        int area = 0;
        int left = 0;
        int right = n-1;

        while(left < right){

            int h = Math.min(height[left], height[right]);

            int gap = right - left;

            area = Math.max(area,h*gap);

            if(height[left] < height[right]){
                left++;
            }
            else{
                right--;
            }
        }

        return area;

    }
}