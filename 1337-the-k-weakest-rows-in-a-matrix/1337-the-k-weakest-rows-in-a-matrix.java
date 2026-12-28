class Solution {

    int m,n;
    public int[] kWeakestRows(int[][] mat, int k) {
        m = mat.length;
        n = mat[0].length;

        int[][] sol = new int[m][2];
        for(int i = 0;i<m;i++){
            int soldiers = 0;

            for(int j = 0;j<n;j++){
                soldiers+=mat[i][j];
            }
            sol[i][0] = i;
            sol[i][1] = soldiers;
        }
        Arrays.sort(sol, (a,b) -> Integer.compare(a[1],b[1]));
        int[] ans = new int[k];
        for(int i = 0;i<k;i++){
            ans[i] = sol[i][0];
        }
        return ans;
    }
}