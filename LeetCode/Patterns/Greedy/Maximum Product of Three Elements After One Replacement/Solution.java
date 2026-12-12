class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
        }
       Arrays.sort(nums);
       int n=nums.length;
       int result= nums[n-1]*nums[n-2];
        result = result*100000;
       return result;
    }
}