class Solution {

    public int countPyramids(int[][] grid) {
        int result = 0;

        result += countInvert(grid.clone());

        rev(grid);

        result += countInvert(grid.clone());

        return result;
    }

    private int countInvert(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dp = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            dp[i] = grid[i].clone();
        }

        int result = 0;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) {
                if (dp[i][j] > 0 && dp[i - 1][j] > 0) {
                    dp[i][j] = Math.min(dp[i - 1][j], Math.min(dp[i - 1][j - 1], dp[i - 1][j + 1])) + 1;
                    result += dp[i][j] - 1;
                }
            }
        }

        return result;
    }

    private void rev(int[][] grid) {
        for (int i = 0; i < grid.length / 2; i++) {
            int[] temp = grid[i];
            grid[i] = grid[grid.length - 1 - i];
            grid[grid.length - i - 1] = temp;
        }
    }
}