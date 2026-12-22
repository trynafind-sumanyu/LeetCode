class Solution {

    int m, n;

    public int numEnclaves(int[][] grid) {
        m = grid.length;
        n = grid[0].length;

        //Apply dfs on only boundary cells cause if the cells connects to it we can all walk off to boundary 
        //hence closed inside cells will ever be traversed thus only boundary cells are targeted for dfs
        for (int r = 0; r < m; r++) {
            // first col
            if (grid[r][0] == 1) {
                dfs(grid, r, 0);
            }

            //last col
            if (grid[r][n - 1] == 1) {
                dfs(grid, r, n - 1);
            }
        }

        for (int c = 0; c < n; c++) {
            //first row
            if (grid[0][c] == 1) {
                dfs(grid, 0, c);
            }

            //last row
            if (grid[m - 1][c] == 1) {
                dfs(grid, m - 1, c);
            }
        }
        int count = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    count++;
                }
            }
        }
        return count;
    }

    private void dfs(int[][] grid, int r, int c) {

        if (r >= m || r < 0 || c >= n || c < 0) {
            return;
        }

        if (grid[r][c] == 0) {
            return;
        }

        grid[r][c] = 0;

        dfs(grid, r, c - 1); //left
        dfs(grid, r, c + 1); //right
        dfs(grid, r + 1, c); //down
        dfs(grid, r - 1, c); //up

    }
}