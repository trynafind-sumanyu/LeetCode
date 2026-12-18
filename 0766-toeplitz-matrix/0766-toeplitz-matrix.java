class Solution {
    public boolean isToeplitzMatrix(int[][] matrix) {
        
        int row = matrix.length;
        int col = matrix[0].length;

        for(int i =0;i<row;i++){
            int r = i;
            int c = 0;
            int elem = matrix[r][c];
            while(r < row && c < col){
                if(matrix[r][c] != elem){
                    return false;
                }

                r++;
                c++;
            }
        }

        
        for(int i =0;i<col;i++){
            int c = i;
            int r = 0;
            int elem = matrix[r][c];
            while(r < row && c < col){
                if(matrix[r][c] != elem){
                    return false;
                }

                r++;
                c++;
            }
        }


        return true;
    }

}