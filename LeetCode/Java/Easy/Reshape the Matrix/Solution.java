class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m=mat.length;
        int n=mat[0].length;
        if((m*n) != (r*c)) return mat;
        int[] x=new int[m * mat[0].length];
        int k=0;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                x[k++]=mat[i][j];
            }
        }
        int k1=0;
        int[][] arr=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=x[k1++];
            }
        }
        return arr;
    }
}