class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            list.add(nums[i]);
        }
        for(int i=0;i<operations.length;i++){
            if(list.contains(operations[i][0])){
                int idx = list.indexOf(operations[i][0]);
                nums[idx]=operations[i][1];
                list.set(list.indexOf(operations[i][0]),operations[i][1]);
            }
        }
        return nums;
    }
}