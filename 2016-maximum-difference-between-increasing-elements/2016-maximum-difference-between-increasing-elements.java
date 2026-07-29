class Solution {
    public int maximumDifference(int[] nums) {

        int left = nums[0];
        int max = -1;

        for (int right = 1; right < nums.length; right++) {

            if (nums[right] > left) {
                max = Math.max(max, nums[right] - left);
            } else {
                left = nums[right];
            }
        }

        return max;
    }
}