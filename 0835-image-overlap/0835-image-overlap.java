class Solution {
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n = img1.length;

        int max = 0;
        for(int row_offset = -n+1;row_offset < n;row_offset++){
            for(int col_offset = -n+1;col_offset<n;col_offset++){
                max = Math.max(max,countOverlap(img1, img2,row_offset,col_offset));
            }
        }

        return max;
    }

    private int countOverlap(int[][] A, int[][] B, int row_offset, int col_offset){
        int n = A.length;
        int count = 0;
        for(int i = 0;i<n;i++){
            if(row_offset + i < 0 || row_offset + i>=n ){
                continue;
            }
            for(int j = 0;j<n;j++){
                if(col_offset+j < 0 || j+col_offset >= n){
                    continue;
                }
                if(A[i][j] == 1 && B[i+row_offset][j+col_offset] == 1){
                    count++;
                }
            }
        }

        return count;
    }
}