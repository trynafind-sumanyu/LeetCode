class Solution {
    public int shortestPath(int[][] grid, int k) {
        int row = grid.length;
        int col = grid[0].length;

        Deque<int[]> q = new ArrayDeque<>();

        int[][] directions = new int[][]{{-1,0},{0,1},{1,0},{0,-1}};

        boolean[][][] visited = new boolean[row][col][k+1];

        int steps = 0;
        q.add(new int[]{0,0,k});

        while(!q.isEmpty()) {
            int size = q.size();

            while(size-- > 0){
                int[] temp = q.pollFirst();

                int curr_i = temp[0];
                int curr_j = temp[1];
                int obs = temp[2];

                if(curr_i == row-1 && curr_j == col-1){
                    return steps;
                }

                for(int[] direction : directions){
                    int new_i  = curr_i + direction[0];
                    int new_j =  curr_j + direction[1];

                    if(new_i < 0 || new_i >= row || new_j < 0 || new_j >= col){
                        continue;
                    }

                    if(grid[new_i][new_j] == 0 && !visited[new_i][new_j][obs]){
                        visited[new_i][new_j][obs] = true;
                        q.addLast(new int[]{new_i,new_j,obs});
                    }
                    else if(grid[new_i][new_j] == 1 && obs > 0 && !visited[new_i][new_j][obs-1] ){
                        visited[new_i][new_j][obs-1] = true;
                        q.addLast(new int[]{new_i,new_j,obs-1});
                    }
                }
                

            }
            steps++;
            
        }
        return -1;
    }
}