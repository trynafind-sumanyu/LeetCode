class Solution {

    int m, n;

    int[][] directions = {
            { -1, 0 },
            { 1, 0 }, { 0, -1 },
            { 0, 1 }
    };

    public int shortestBridge(int[][] grid) {
        m = grid.length;
        n = grid[0].length;

        boolean[][] visitedCells = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1) { // Found First island
                    dfs(grid, i, j, visitedCells);
                    return bfs(grid, visitedCells);
                }
            }
        }

        return -1;

    }

    private boolean isSafe(int i, int j) {

        if (i < 0 || i >= m || j < 0 || j >= n) {
            return false;
        }
        return true;
    }

    private void dfs(int[][] grid, int i, int j, boolean[][] visitedCells) {

        if (!isSafe(i, j) || grid[i][j] == 0 || visitedCells[i][j]) {
            return;
        }

        visitedCells[i][j] = true;

        for (int[] dir : directions) {

            int new_i = i + dir[0];
            int new_j = j + dir[1];

            dfs(grid, new_i, new_j, visitedCells);
        }
    }

    private int bfs(int[][] grid, boolean[][] visitedCells) {

        Queue<int[]> q = new ArrayDeque<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (visitedCells[i][j]) {
                    q.add(new int[] { i, j });
                }
            }
        }

        int level = 0;

        while (!q.isEmpty()) {
            int len = q.size();

            while (len-- > 0) {
                int[] curr = q.poll();

                int x = curr[0];
                int y = curr[1];

                for (int[] dir : directions) {

                    int new_x = x + dir[0];
                    int new_y = y + dir[1];

                    if (isSafe(new_x, new_y) && !visitedCells[new_x][new_y]) {
                        if (grid[new_x][new_y] == 1) { //found second island
                            return level;
                        }

                        visitedCells[new_x][new_y] = true;
                        q.add(new int[] { new_x, new_y });
                    }
                }

            }
            level++;
        }

        return level;

    }
}