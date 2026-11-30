class Solution {
    public int[] findErrorNums(int[] nums) {
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        int x=0;
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){
                x=nums[i];
            }else{
                set.add(nums[i]);
            }
        }
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum +=nums[i];
        }
        int val=(n*(n+1))/2;
        return new int[]{x,val-sum+x};
    }
}