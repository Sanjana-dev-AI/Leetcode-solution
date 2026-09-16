class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int right = 0;
        int n = nums.length;
        int i = 0;
        int ans = Integer.MAX_VALUE;
        int sum = 0;

        while (right < n) {
            sum = sum + nums[right];

            while (sum >= target) {
                ans = Math.min(ans, right - i + 1);
                sum = sum - nums[i];
                i++;
            }

            right++;
        }

        return ans == Integer.MAX_VALUE ? 0 : ans;
    }
}