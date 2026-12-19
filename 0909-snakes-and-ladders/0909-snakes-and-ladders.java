class Solution {
    public int snakesAndLadders(int[][] board) {

        int n = board.length;

        int steps = 0;
        Deque<Integer> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];

        q.add(1);
        visited[n - 1][0] = true;

        while (!q.isEmpty()) {
            int size = q.size();

            while (size-- > 0) {
                int x = q.pop();

                if (x == n * n) {
                    return steps;
                }

                for (int k = 1; k <= 6; k++) {
                    if (x + k > n * n) {
                        break;
                    }

                    int val = x + k;
                    int[] coord = getCord(val, n);

                    int r = coord[0];
                    int c = coord[1];

                    if (visited[r][c]) {
                        continue;
                    }
                    visited[r][c] = true;

                    if (board[r][c] == -1) {
                        q.addLast(val);
                    }
                    else {
                        q.addLast(board[r][c]);
                    }
                }
            }
            steps++;
        }

        return -1;
    }

    private int[] getCord(int num, int n) {
        int top_row = (num - 1) / n;
        int bottom_row = (n - 1) - top_row;

        int col = (num - 1) % n;

        if ((n % 2 == 0 && bottom_row % 2 == 0) || (n % 2 == 1 && bottom_row % 2 == 1)) {
            col = (n - 1) - col;
        }

        return new int[]{bottom_row, col};
    }
}