class Solution {
    public int[][] diagonalSort(int[][] mat) {
        int row = mat.length;
        int col = mat[0].length;
        
        for(int i = 0;i<row;i++){
            sorting(mat,i,0,row,col);
        }

        for(int j = 0;j<col;j++){
            sorting(mat,0,j,row,col);
        }

        return mat;
    }

    private void sorting(int[][] mat,int row, int col, int m, int n){
        int i = row;
        int j = col;
        List<Integer> lst = new ArrayList<>();
        while(i < m && j < n){
            lst.add(mat[i][j]);
                i++;
                j++;
        }

        Collections.sort(lst);
        int k = 0;
        for(i = row,j=col; i < m && j <n;i++,j++){
            mat[i][j] = lst.get(k++);
        }
    }
}