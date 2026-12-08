class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long[] suffix = new long[n];

        prefix[0] = nums[0];
        suffix[n - 1] = nums[n - 1];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        long min = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n - 1; i++) {
            long x = prefix[i] / (i + 1);
            long y = suffix[i + 1] / (n - i - 1);

            long value = Math.abs(x - y);

            if (value < min) {
                min = value;
                result = i;
            }
        }

        long value = prefix[n - 1] / n;

        if (value < min) {
            result = n - 1;
        }

        return result;
    }
}