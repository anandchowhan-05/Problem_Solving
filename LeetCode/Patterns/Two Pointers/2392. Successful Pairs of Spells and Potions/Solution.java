class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int[] res=new int[spells.length];
        int b=0;
        Arrays.sort(potions);
        for(int i=0;i<spells.length;i++){
            double x = (double)success;
            double value = Math.ceil(x/spells[i]);
            int cnt = potions.length - midVal(potions,value);
            // int cnt=0;
            // for(int j=0;j<potions.length;j++){
            //     long ans = (long)(spells[i]*potions[j]);
            //     if(ans >= success) cnt++;
            // }
            res[i]=cnt;
        }
        return res;
    }
    public int midVal(int[] arr, double target){
        int low=0;
        int high = arr.length-1;
        int ans=arr.length;
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid] >= target){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ans;
    }
}