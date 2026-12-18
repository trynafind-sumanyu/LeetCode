class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b) -> Integer.compare(a[1],b[1])) ;

        int n = points.length;
        int ans = 1;
        int[] prev = points[0];
        for (int i = 1; i < n; i++) {
            if(prev[1] >= points[i][0]){
                continue;
            }
            else{
                prev = points[i];
                ans++;
            }
        }
        return ans;
    }
}