class Solution {
    public int matrixSum(int[][] nums) {
        int ans = 0;
        int m = nums.length;
        int n = nums[0].length;

        // Sort each row
        for (int[] row : nums) {
            Arrays.sort(row);
        }

        // Find maximum in each column
        for (int j = 0; j < n; j++) {
            int max = 0;
            for (int i = 0; i < m; i++) {
                max = Math.max(max, nums[i][j]);
            }
            ans += max;
        }

        return ans;
    }
}