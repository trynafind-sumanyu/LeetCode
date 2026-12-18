class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n =  intervals.length;

        List<int[]> res = new ArrayList<>();
        int idx=0;

        //Non overlapping starting intervals
        while(idx < n && intervals[idx][1] < newInterval[0]){
            res.add(intervals[idx]);
            idx++;
        }

        //Overlapping intervals
        while (idx < n && intervals[idx][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[idx][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[idx][1]);
            idx++;
        }
        res.add(newInterval);

        //Last non overlapping intervals
        while(idx < n){
            res.add(intervals[idx++]);
        }

        return res.toArray(new int[res.size()][]);

    }
}