
class Solution {
    public int distinctSubseqII(String s) {
        final long MOD = 1_000_000_007;
        int n = s.length();

        // dp[i] = number of distinct subsequences
        // of first i characters, including empty subsequence
        long[] dp = new long[n + 1];
        dp[0] = 1;

        // last[c] = 1-based position of previous occurrence
        int[] last = new int[26];

        for (int i = 1; i <= n; i++) {
            int c = s.charAt(i - 1) - 'a';

            // Every previous subsequence can:
            // 1. Not take current character
            // 2. Take current character
            dp[i] = (2 * dp[i - 1]) % MOD;

            // Remove duplicates caused by previous occurrence
            if (last[c] != 0) {
                dp[i] = (dp[i] - dp[last[c] - 1] + MOD) % MOD;
            }

            // Store current position (1-based)
            last[c] = i;
        }

        // Remove empty subsequence
        return (int) ((dp[n] - 1 + MOD) % MOD);
    }
}

