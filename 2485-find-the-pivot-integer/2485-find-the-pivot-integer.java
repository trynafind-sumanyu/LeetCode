class Solution {
    public int pivotInteger(int n) {
   
        int total = (int)((long)n*(n+1))/2 ;
        int sum = 0;
        for(int i = 1;i<=n;i++){
            int revSum = total-sum;
            sum += i;
            if(sum == revSum){
                return i;
            }
        }

        return -1;
    }
}