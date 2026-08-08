class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int[] ans = new int[m];

        // last[j] = last possible index in word1
        // from which word2[j..m-1] can be matched
        int[] last = new int[m];
        java.util.Arrays.fill(last, -1);

        int i = n - 1;
        int j = m - 1;

        while (i >= 0 && j >= 0) {
            if (word1.charAt(i) == word2.charAt(j)) {
                last[j] = i;
                j--;
            }
            i--;
        }

        // If word2 cannot be formed even without mismatch
        // then we may still use one mismatch, so don't return here.

        boolean canMismatch = true;
        j = 0;

        for (i = 0; i < n && j < m; i++) {

            // Exact match
            if (word1.charAt(i) == word2.charAt(j)) {
                ans[j] = i;
                j++;
            }

            // Use our one allowed mismatch
            else if (canMismatch &&
                     (j == m - 1 || i < last[j + 1])) {

                ans[j] = i;
                j++;
                canMismatch = false;
            }
        }

        if (j < m) {
            return new int[0];
        }

        return ans;
    }
}