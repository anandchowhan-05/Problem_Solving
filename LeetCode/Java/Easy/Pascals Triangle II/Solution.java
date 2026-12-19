class Solution {
    public List<Integer> getRow(int rowIndex) {
        int[][] value=new int[rowIndex+1][rowIndex+1];
        for(int i=0;i <= rowIndex;i++){
            int x=i;
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    value[i][j]=1;
                }else{
                    value[i][j] = value[i-1][j-1] + value[i-1][j];
                }
            }
        }
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<=rowIndex;i++){
           
           list.add(value[rowIndex][i]); 
        }
        return list;
    }
}