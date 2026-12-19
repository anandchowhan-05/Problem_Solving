class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int ans = triangle.get(0).get(0);
        int min=0;
        int j=0;
        for(int i=0;i<triangle.size()-1;i++){
            if(triangle.get(i+1).get(j) >= triangle.get(i+1).get(j+1)){
                min = triangle.get(i+1).get(j+1);
                ans += min;
                j=j+1;  
            }else{
                min = triangle.get(i+1).get(j);
                ans += min;  
            }
            // min = Math.min(triangle.get(i+1).get(j),triangle.get(i+1).get(j+1));
            // ans += min;
        }
        return ans;
    }
}