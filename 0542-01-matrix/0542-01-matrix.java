class Solution {

    public record Pair<F, S>(F first, S second) {}

    int m, n;

    int[][] directions = { { -1, 0 }, { 0, -1 }, { 0, 1 }, { 1, 0 } };

    public int[][] updateMatrix(int[][] mat) {
        m = mat.length;
        n = mat[0].length;

        int[][] res = new int[m][n];

        for (int[] r : res) {
            Arrays.fill(r, -1);
        }

        Queue<Pair<Integer, Integer>> q = new ArrayDeque<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    res[i][j] = 0;
                    q.add(new Pair<>(i, j));
                }
            }
        }

        while (!q.isEmpty()) {

            Pair<Integer, Integer> p = q.poll();

            int curr_i = p.first;
            int curr_j = p.second;

            for (int[] dir : directions) {
                int new_i = dir[0] + curr_i;
                int new_j = dir[1] + curr_j;

                if (new_i >= 0 && new_i < m && new_j >= 0 && new_j < n && res[new_i][new_j] == -1) {
                    res[new_i][new_j] = res[curr_i][curr_j] + 1;
                    q.add(new Pair<>(new_i,new_j));
                }
            }
        }

        return res;
    }
}