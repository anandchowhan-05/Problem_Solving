class Solution {
    public List<List<Integer>> generate(int numRows) {
        int[][] value=new int[numRows][numRows];
        for(int i=0;i < numRows;i++){
            int x=i;
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    value[i][j]=1;
                }else{
                    value[i][j] = value[i-1][j-1] + value[i-1][j];
                }
            }
        }
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer> next=new ArrayList<>();
            for(int j=0;j<=i;j++){
                next.add(value[i][j]);
            }
            list.add(next);
        }
        return list;
    }
}