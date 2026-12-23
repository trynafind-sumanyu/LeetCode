class Solution {
    public int minimumOperations(int[] nums, int start, int goal) {
        
        Queue<Integer> q = new ArrayDeque<>();
         boolean[] visited = new boolean[1001];
        q.add(start);
        visited[start] = true;
        int level = 0;
        while(!q.isEmpty()){

            int size = q.size();

            while(size-- > 0){
                int num = q.poll();

                if(num == goal){
                    return level;
                }

                if(num < 0 || num > 1000){
                    continue;
                }

                for(int i : nums){
                    int[] nextVals = {num + i, num - i, num ^ i};
                    for (int next : nextVals) {
                        if (next == goal) {
                            return level + 1;
                        }
                        if (next >= 0 && next <= 1000 && !visited[next]) {
                            visited[next] = true;
                            q.add(next);
                        }
                    }
                }
            }
            level++;
        }
        return -1;
    }
}