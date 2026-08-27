class Solution {
    public String lexGreaterPermutation(String s, String target) {
        int[] cnt = new int[26];

        for (char c : s.toCharArray())
            cnt[c - 'a']++;

        // Try every possible position from right to left.
        for (int i = target.length() - 1; i >= 0; i--) {

            // Characters used by target[0..i-1]
            int[] rem = cnt.clone();

            boolean possible = true;
            for (int j = 0; j < i; j++) {
                int x = target.charAt(j) - 'a';
                if (--rem[x] < 0) {
                    possible = false;
                    break;
                }
            }

            if (!possible) continue;

            int x = target.charAt(i) - 'a';

            // Pick smallest character > target[i]
            for (int c = x + 1; c < 26; c++) {
                if (rem[c] > 0) {
                    rem[c]--;

                    StringBuilder ans = new StringBuilder();
                    ans.append(target, 0, i);
                    ans.append((char) ('a' + c));

                    // Remaining characters in sorted order
                    for (int k = 0; k < 26; k++) {
                        while (rem[k]-- > 0)
                            ans.append((char) ('a' + k));
                    }

                    return ans.toString();
                }
            }
        }

        return "";
    }
}