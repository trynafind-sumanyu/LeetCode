class Solution {
    public int minOperations(int[] nums, int k) {
        
        PriorityQueue<Long> pq = new PriorityQueue<>();

        for(int i : nums){
            pq.add((long)i);
        }

        int opr = 0;

        while(!pq.isEmpty()){
            if(pq.size() == 1){
                return opr;
            }

            long num1 = pq.poll();
            if(num1 >= k){
                return opr;
            }
            long num2 = pq.poll();

            pq.add(num1*2 + num2);
            opr++;
        }
        return opr;
    }
}