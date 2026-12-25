class Solution {

    int[][] directions = {
            { -1, 0 },
            { 0, -1 }, { 0, 1 },
            { 1, 0 }
    };

    public int shortestPathAllKeys(String[] grid) {
        int m = grid.length;
        int n = grid[0].length();

        Queue<List<Integer>> q = new ArrayDeque<>();

        int keys = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i].charAt(j) == '@') {
                    q.offer(new ArrayList<>(Arrays.asList(i, j, 0, 0)));
                } else if (grid[i].charAt(j) >= 'a' && grid[i].charAt(j) <= 'z') {
                    keys++;
                }

            }
        }

        int final_key_status_decimal = (int) Math.pow(2, keys) - 1;

        boolean[][][] visited = new boolean[m][n][final_key_status_decimal + 1];

        for (boolean[][] a : visited) {
            for (boolean[] b : a) {
                Arrays.fill(b, false);
            }
        }

        while (!q.isEmpty()) {

            List<Integer> temp = q.poll();

            int i = temp.get(0);
            int j = temp.get(1);
            int steps = temp.get(2);
            int curr_key_status_decimal = temp.get(3);

            if (curr_key_status_decimal == final_key_status_decimal) {
                return steps;
            }

            for(int[] dir : directions){

                int new_i = i + dir[0];
                int new_j = j + dir[1];

                if(new_i < m && new_i >= 0 && new_j < n && new_j >= 0 && grid[new_i].charAt(new_j) != '#'){

                    char ch = grid[new_i].charAt(new_j);

                    if(ch >= 'A' && ch <= 'Z'){  // if it is lock

                        if(!visited[new_i][new_j][curr_key_status_decimal] && ((curr_key_status_decimal >> (ch - 'A')) & 1) == 1){ // visited toh nhi h khi already && we should have its key
                            visited[new_i][new_j][curr_key_status_decimal] = true;
                            q.offer(new ArrayList<>(Arrays.asList(new_i, new_j, steps+1, curr_key_status_decimal)));
                        }

                    }
                    else if(ch >= 'a' && ch <= 'z'){ // if it is a key

                        int new_key_status_decimal = curr_key_status_decimal | (1 << (ch - 'a') );

                        if(!visited[new_i][new_j][new_key_status_decimal] ){ 
                            visited[new_i][new_j][new_key_status_decimal] = true;
                            q.offer(new ArrayList<>(Arrays.asList(new_i, new_j, steps+1, new_key_status_decimal)));
                        }

                    }
                    else { // it is the way '.'
                        if(!visited[new_i][new_j][curr_key_status_decimal]){

                            visited[new_i][new_j][curr_key_status_decimal] = true;
                            q.offer(new ArrayList<>(Arrays.asList(new_i, new_j, steps+1, curr_key_status_decimal)));

                        }
                    }
                }

            }

        }

        return -1;

    }
}