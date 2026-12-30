class Solution {
    public long extremumRatioSum(int[] nums) {
        int n=nums.length;
        long ans=1;
        long cnt=1;
        for(int i=1;i<n;i++){
            ans ++;
            if(nums[i]==nums[i-1]){
                cnt++;
            }else{
                ans += ((cnt-1)*cnt)/2;
                cnt = 1;
            }
        }
        ans += ((cnt-1)*cnt)/2;
        return ans;
    }
}