class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int ans = 0;

        int left = 0;
        int right = n - 1;

        while(left < right) {
            int min = Math.min(height[left], height[right]);

            int area = min * (right - left);

            ans = Math.max(ans, area);

            if(height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return ans;
    }
}