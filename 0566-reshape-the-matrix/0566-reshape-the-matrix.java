class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;

        if((m*n) != (r*c)) return mat;

        int ans[][] = new int[r][c];
        int k=0;


        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(k < (m*n)){
                    ans[i][j] = mat[k/n][k%n];
                    k++;
                }
            }
        }
        return ans;
    }
}