import java.util.*;

class Solution {
    public String lexPalindromicPermutation(String s, String target) {
        int n = s.length();

        // Count characters in s
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Check if a palindrome is possible
        int odd = 0;
        int middle = -1;

        for (int i = 0; i < 26; i++) {
            if ((freq[i] & 1) != 0) {
                odd++;
                middle = i;
            }
        }

        if (odd > 1) {
            return "";
        }

        // Build the multiset for the left half
        int[] half = new int[26];
        for (int i = 0; i < 26; i++) {
            half[i] = freq[i] / 2;
        }

        int m = n / 2;

        /*
         * We need the smallest possible left half such that
         * the resulting palindrome is > target.
         *
         * Since palindrome ordering is determined by the left half,
         * we can work only with target[0 .. m-1].
         */

        char[] targetHalf = new char[m];
        for (int i = 0; i < m; i++) {
            targetHalf[i] = target.charAt(i);
        }

        // Find the smallest permutation of half that is >= targetHalf.
        String left = findNext(half, targetHalf);

        if (left == null) {
            return "";
        }

        String answer = buildPalindrome(left, middle);

        if (answer.compareTo(target) > 0) {
            return answer;
        }

        /*
         * left is exactly equal to target's first half, but its
         * palindrome is not greater than target.
         *
         * Therefore find the next permutation of the left half.
         */
        char[] next = left.toCharArray();

        if (!nextPermutation(next)) {
            return "";
        }

        return buildPalindrome(new String(next), middle);
    }

    /*
     * Find the lexicographically smallest permutation of the given
     * multiset that is >= targetHalf.
     */
    private String findNext(int[] counts, char[] targetHalf) {
        int m = targetHalf.length;

        char[] result = new char[m];

        /*
         * First, try to match targetHalf exactly as far as possible.
         */
        int[] remaining = counts.clone();

        int matched = 0;

        while (matched < m) {
            int c = targetHalf[matched] - 'a';

            if (remaining[c] == 0) {
                break;
            }

            result[matched] = targetHalf[matched];
            remaining[c]--;
            matched++;
        }

        /*
         * Case 1:
         * We matched the entire target half.
         *
         * This is the smallest half >= targetHalf.
         */
        if (matched == m) {
            return new String(result);
        }

        /*
         * Case 2:
         * We couldn't match targetHalf[matched].
         *
         * Try making the current position larger.
         */
        int targetChar = targetHalf[matched] - 'a';

        for (int c = targetChar + 1; c < 26; c++) {
            if (remaining[c] > 0) {
                result[matched] = (char) ('a' + c);
                remaining[c]--;

                fillSmallest(result, matched + 1, remaining);

                return new String(result);
            }
        }

        /*
         * Case 3:
         * We can't make the current position larger.
         *
         * Backtrack to the RIGHTMOST matched position.
         */
        for (int pos = matched - 1; pos >= 0; pos--) {

            /*
             * Restore every character from pos onward.
             *
             * This is the important part missing in the previous code.
             */
            int[] cnt = remaining.clone();

            for (int j = pos; j < matched; j++) {
                cnt[result[j] - 'a']++;
            }

            int current = result[pos] - 'a';

            /*
             * Replace result[pos] with the smallest available
             * character greater than it.
             */
            for (int c = current + 1; c < 26; c++) {
                if (cnt[c] > 0) {
                    result[pos] = (char) ('a' + c);
                    cnt[c]--;

                    fillSmallest(result, pos + 1, cnt);

                    return new String(result);
                }
            }
        }

        return null;
    }

    /*
     * Fill result[start...] with the smallest possible characters.
     */
    private void fillSmallest(char[] result, int start, int[] counts) {
        int pos = start;

        for (int c = 0; c < 26; c++) {
            while (counts[c] > 0) {
                result[pos++] = (char) ('a' + c);
                counts[c]--;
            }
        }
    }

    /*
     * Build:
     *
     * left + middle + reverse(left)
     */
    private String buildPalindrome(String left, int middle) {
        StringBuilder sb = new StringBuilder();

        sb.append(left);

        if (middle != -1) {
            sb.append((char) ('a' + middle));
        }

        sb.append(new StringBuilder(left).reverse());

        return sb.toString();
    }

    /*
     * Standard next permutation.
     *
     * Returns false if this is already the largest permutation.
     */
    private boolean nextPermutation(char[] a) {
        int i = a.length - 2;

        while (i >= 0 && a[i] >= a[i + 1]) {
            i--;
        }

        if (i < 0) {
            return false;
        }

        int j = a.length - 1;

        while (a[j] <= a[i]) {
            j--;
        }

        char temp = a[i];
        a[i] = a[j];
        a[j] = temp;

        Arrays.sort(a, i + 1, a.length);

        return true;
    }
}