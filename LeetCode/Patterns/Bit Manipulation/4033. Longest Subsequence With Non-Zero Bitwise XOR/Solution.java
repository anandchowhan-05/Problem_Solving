class Solution {
    public int longestSubsequence(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int sum=0;
        for(int ele:nums){
            set.add(ele);
            sum = sum^ele; 
        }
        if(sum != 0) return nums.length;
        return nums.length-1;
    }
}