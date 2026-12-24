class Solution {
    public int longestSubsequence(int[] nums) {
        int cnt=0;
        int sum=0;
        for(int ele:nums){
            sum = sum^ele;
            if(ele==0) cnt++; 
        }
        if(sum != 0) return nums.length;
        if(cnt==nums.length) return 0;
        return nums.length-1;
    }
}