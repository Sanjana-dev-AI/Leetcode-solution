class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {

        int n = nums.length;

        for (int i = 0; i < k; i++) {

            int minIndex = 0;

            // minimum element ka index find karo
            for (int j = 1; j < n; j++) {

                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }

            // minimum ko multiply karo
            nums[minIndex] = nums[minIndex] * multiplier;
        }

        return nums;
    }
}