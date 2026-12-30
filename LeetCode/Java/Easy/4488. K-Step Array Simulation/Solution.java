class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] x=new int[nums.length];
        while(k-- > 0){
            if(nums[0] <= nums[1]){
               x[0] = nums[0]-1; 
            }else{
                x[0] = nums[0];
            }
            for(int i=1;i<nums.length-1;i++){
                if(nums[i] > nums[i - 1] && nums[i] <= nums[i + 1]){
                    x[i] = nums[i];
                }else if(nums[i] > nums[i - 1]){
                    x[i]=nums[i]+1;
                }else if(nums[i] <= nums[i + 1]){
                    x[i]=nums[i]-1;
                }
            }
            if(nums[nums.length-1] > nums[nums.length-2]){
                x[nums.length-1]=nums[nums.length-1]+1;
            }else{
                x[nums.length-1]=nums[nums.length-1];
            }
            nums = x.clone();
        }
        return nums;
    }
}