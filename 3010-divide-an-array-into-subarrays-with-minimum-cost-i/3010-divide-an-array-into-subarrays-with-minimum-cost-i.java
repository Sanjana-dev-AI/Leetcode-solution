import java.util.Arrays;

class Solution {

    int[][] dp;
    int[] nums;
    int n;
    final int INF = 100000000;

    public int minimumCost(int[] nums) {
        this.nums = nums;
        n = nums.length;

        dp = new int[n][4];

        for (int[] row : dp)
            Arrays.fill(row, -1);

        return solve(0, 3);
    }

    private int solve(int index, int parts) {

        if (parts == 1) {
            if (index < n)
                return nums[index];
            return INF;
        }

        if (index >= n)
            return INF;

        if (dp[index][parts] != -1)
            return dp[index][parts];

        int ans = INF;

        // Current subarray ends at 'end'
        for (int end = index; end <= n - parts; end++) {
            ans = Math.min(ans,
                    nums[index] + solve(end + 1, parts - 1));
        }

        return dp[index][parts] = ans;
    }
}