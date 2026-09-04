import java.util.*;

class Solution {
    public String longestDupSubstring(String s) {
        int n = s.length();

        long mod1 = 1_000_000_007L;
        long mod2 = 1_000_000_009L;
        long base = 911382323L;

        long[] pow1 = new long[n + 1];
        long[] pow2 = new long[n + 1];

        long[] hash1 = new long[n + 1];
        long[] hash2 = new long[n + 1];

        pow1[0] = 1;
        pow2[0] = 1;

        for (int i = 0; i < n; i++) {
            pow1[i + 1] = (pow1[i] * base) % mod1;
            pow2[i + 1] = (pow2[i] * base) % mod2;

            int value = s.charAt(i) - 'a' + 1;

            hash1[i + 1] = (hash1[i] * base + value) % mod1;
            hash2[i + 1] = (hash2[i] * base + value) % mod2;
        }

        int low = 1;
        int high = n - 1;

        int bestStart = 0;
        int bestLen = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int start = findDuplicate(
                s, mid,
                hash1, hash2,
                pow1, pow2,
                mod1, mod2
            );

            if (start != -1) {
                bestStart = start;
                bestLen = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return s.substring(bestStart, bestStart + bestLen);
    }

    private int findDuplicate(
        String s,
        int len,
        long[] hash1,
        long[] hash2,
        long[] pow1,
        long[] pow2,
        long mod1,
        long mod2
    ) {
        HashSet<String> set = new HashSet<>();

        for (int i = 0; i + len <= s.length(); i++) {

            long h1 = (
                hash1[i + len]
                - (hash1[i] * pow1[len]) % mod1
                + mod1
            ) % mod1;

            long h2 = (
                hash2[i + len]
                - (hash2[i] * pow2[len]) % mod2
                + mod2
            ) % mod2;

            String key = h1 + "#" + h2;

            if (set.contains(key)) {
                return i;
            }

            set.add(key);
        }

        return -1;
    }
}