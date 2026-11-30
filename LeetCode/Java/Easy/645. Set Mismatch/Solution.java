class Solution {
    public int[] findErrorNums(int[] nums) {
       int n=nums.length;
       int sum=0;
       for(int i=0;i<n;i++){
        sum +=nums[i];
       }
       int total=(n*(n+1))/2;
       int dup=0;
       HashSet<Integer> set=new HashSet<>();
       for(int i=0;i<n;i++){
        if(set.contains(nums[i])){
            dup=nums[i];
        }else{
            set.add(nums[i]);
        }
       }
       int missing=total-sum+dup;
       return new int[]{dup,missing}; 
    }
}