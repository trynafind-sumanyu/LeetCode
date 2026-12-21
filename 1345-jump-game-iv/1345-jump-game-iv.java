class Solution {
    public int minJumps(int[] nums) {

        Map<Integer,List<Integer>> map = new HashMap<>();

        for(int i = 0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.get(nums[i]).add(i);
            }
            else{
                map.put(nums[i],new ArrayList<>(List.of(i)));
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[nums.length];

        int steps = 0;

        q.add(0);
        visited[0] = true;

        while(!q.isEmpty()){
            int size = q.size();

            while(size-- > 0){
                int front = q.poll();

                if(front == nums.length-1){
                    return steps;
                }

                int left = front - 1;
                int right = front + 1;

                if(left >= 0 && !visited[left]){
                    q.add(left);
                    visited[left] = true;
                }
                if(right < nums.length && !visited[right]){
                    q.add(right);
                    visited[right] = true;
                }

                if(map.containsKey(nums[front])) {
                    for (int i : map.get(nums[front])) {
                        if (!visited[i]) {
                            q.add(i);
                            visited[i] = true;
                        }
                    }
                    map.remove(nums[front]);
                }


            }
            steps++;
        }

        return steps;
    }
}