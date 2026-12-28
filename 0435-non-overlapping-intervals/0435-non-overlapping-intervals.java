class Solution {

    //Sorting by starting time
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));

        int count = 0;
        int i = 0,j = 1;

        int n = intervals.length;

        while(j < n){
            int[] curr_interval = intervals[i];
            int[] next_interval = intervals[j];

            int curr_start = curr_interval[0];
            int curr_end = curr_interval[1];

            int next_start = next_interval[0];
            int next_end = next_interval[1];

            if(curr_end <= next_start ){ //no overlapping
                i = j;
                j++;
            }
            else if( curr_end <= next_end){ // overlapping
                j++;
                count++;
            }else if(curr_end > next_end){
                i = j;
                j++;
                count++;
            }
        }
        return count;
    }
}