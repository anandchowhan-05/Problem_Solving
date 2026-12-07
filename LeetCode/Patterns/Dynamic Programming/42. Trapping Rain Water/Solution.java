class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int ans=0;
        int left=0;
        int right=n-1;
        int leftMax=height[left];
        int rightMax=height[right];
        int min=Math.min(leftMax,rightMax);
        left++;
        right--;
        while(left <= right){
            if(height[left]> leftMax){
                leftMax = height[left];
                left++;
            }else if(height[right] > rightMax){
                rightMax= height[right];
                right--;
            }else{
                if(leftMax>rightMax){
                    ans += (rightMax-height[right]);
                    right--;
                }else{
                    ans += (leftMax-height[left]);
                    left++;
                }
            }
        }
        return ans;
    }
}