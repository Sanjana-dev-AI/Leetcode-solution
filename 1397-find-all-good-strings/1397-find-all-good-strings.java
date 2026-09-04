class Solution {
    int MOD = 1000000007;
    String evil;
    int[] lps;
    int[][] next;
    int n;

    public int findGoodStrings(int n, String s1, String s2, String evil) {
        this.n = n;
        this.evil = evil;

        makeLPS();
        makeNext();

        int ans = count(s2) - count(s1);

        if (!s1.contains(evil)) {
            ans++;
        }

        return (ans + MOD) % MOD;
    }

    void makeLPS() {
        lps = new int[evil.length()];

        for (int i = 1, j = 0; i < evil.length(); i++) {
            while (j > 0 && evil.charAt(i) != evil.charAt(j)) {
                j = lps[j - 1];
            }

            if (evil.charAt(i) == evil.charAt(j)) {
                j++;
            }

            lps[i] = j;
        }
    }

    void makeNext() {
        int m = evil.length();
        next = new int[m][26];

        for (int state = 0; state < m; state++) {
            for (int c = 0; c < 26; c++) {

                char ch = (char) ('a' + c);
                int j = state;

                while (j > 0 && evil.charAt(j) != ch) {
                    j = lps[j - 1];
                }

                if (evil.charAt(j) == ch) {
                    j++;
                }

                next[state][c] = j;
            }
        }
    }

    int count(String bound) {
        int m = evil.length();
        long[][][] dp = new long[n + 1][m][2];

        dp[0][0][1] = 1;

        for (int i = 0; i < n; i++) {
            for (int state = 0; state < m; state++) {
                for (int tight = 0; tight < 2; tight++) {

                    long val = dp[i][state][tight];

                    if (val == 0) continue;

                    int limit = tight == 1
                            ? bound.charAt(i) - 'a'
                            : 25;

                    for (int c = 0; c <= limit; c++) {

                        int newState = next[state][c];

                        if (newState == m) continue;

                        int newTight =
                                (tight == 1 && c == limit) ? 1 : 0;

                        dp[i + 1][newState][newTight] =
                                (dp[i + 1][newState][newTight] + val) % MOD;
                    }
                }
            }
        }

        long ans = 0;

        for (int state = 0; state < m; state++) {
            ans = (ans + dp[n][state][0]) % MOD;
            ans = (ans + dp[n][state][1]) % MOD;
        }

        return (int) ans;
    }
}