class Solution {
    public int longestSubsequence(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int sum=0;
        for(int ele:nums){
            set.add(ele);
            sum = sum^ele; 
        }
        if(sum != 0) return nums.length;
        int xor=0;
        int count=0;
        for(int ele:set){
            if((xor ^ ele) != 0){ 
                xor = xor ^ ele;
                count++;
            }
        }
        return count;
    }
}