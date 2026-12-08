class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int[] prefix=new int[n];
        int[] suffix=new int[n];
        prefix[0]=nums[0];
        suffix[n-1]=nums[n-1];
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1]+nums[i];
        }
        for(int i=n-2;i>=0;i--){
            suffix[i] = suffix[i+1]+nums[i];
        }
        int min=Integer.MAX_VALUE;
        int result=0;
        for(int i=0;i<n-1;i++){
            int x = prefix[i]/(i+1);
            int y= suffix[i+1]/(n-i-1);
            int value= Math.abs(x-y);
            if(value < min){
                min=value;
                result=i;
            }
        }
        if((prefix[n-1]/n) < min) result=n-1;
        return result;
    }
}