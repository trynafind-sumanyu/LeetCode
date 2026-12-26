class Solution {
    public long putMarbles(int[] weights, int k) {

        int n = weights.length;

        long[] pairSum = new long[n-1];

        for(int i = 0;i<n-1;i++){
            pairSum[i] = (long)weights[i]+weights[i+1];
        }
        
        Arrays.sort(pairSum);
        long min = 0l;
        long max = 0l;
        for(int i = 0;i<k-1;i++){
            min += pairSum[i];
            max += pairSum[(n-1)-1-i];
        }

        return max-min;
    }
}