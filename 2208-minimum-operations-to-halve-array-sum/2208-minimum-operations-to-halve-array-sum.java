class Solution {
    public int halveArray(int[] nums) {
        double sum = 0;

        PriorityQueue<Double> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for(int i : nums){
            sum += i;
            pq.offer((double)i);
        }
        double target = sum/2;
        int count = 0;

        while(!pq.isEmpty()){

            double num =  pq.poll();
            sum -= num;

            sum += num/2;
            if(sum <= target){
                return ++count;
            }
            pq.add(num/2);
            count++;
        }
        return -1;
    }
}