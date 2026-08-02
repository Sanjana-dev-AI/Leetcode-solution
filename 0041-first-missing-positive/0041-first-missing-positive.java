class Solution {
    public int firstMissingPositive(int[] nums) {
        int count[] = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0 && nums[i] <= nums.length) {
                count[nums[i]]++;
            }
        }

        for (int i = 1; i < count.length; i++) {
            if (count[i] == 0) {
                return i;
            }
        }

        return nums.length + 1;
    }
}