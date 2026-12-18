class Solution {
    public int[] findBall(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;

        int[] ans  = new int[c];

        for(int ball = 0;ball < c; ball++){
            int row = 0;
            int col = ball;

            while(row < r && col < c){
                if(grid[row][col] == 1){
                    if(col == c-1 || grid[row][col+1] == -1){
                        ans[ball] = -1;
                        break;
                    }
                    row++;
                    col++;
                }
                else if(grid[row][col] == -1){
                    if(col == 0 || grid[row][col-1] == 1){
                        ans[ball] = -1;
                        break;
                    }
                    row++;
                    col--;
                }
            }
            ans[ball] = row == r ? col : -1;
        }
        return ans;
    }
}