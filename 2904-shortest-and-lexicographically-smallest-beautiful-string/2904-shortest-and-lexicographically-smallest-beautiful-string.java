class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        int n = s.length();
        int left = 0;
        int ones = 0;

        String ans = "";

        for (int right = 0; right < n; right++) {
            if (s.charAt(right) == '1') {
                ones++;
            }

            // We have exactly k ones.
            if (ones == k) {
                // Remove unnecessary leading zeros.
                while (left < right && s.charAt(left) == '0') {
                    left++;
                }

                String candidate = s.substring(left, right + 1);

                // Candidate is shorter, or same length but lexicographically smaller.
                if (ans.isEmpty()
                        || candidate.length() < ans.length()
                        || (candidate.length() == ans.length()
                            && candidate.compareTo(ans) < 0)) {
                    ans = candidate;
                }

                // Move left past the first '1' so that we can find
                // the next window containing k ones.
                left++;
                ones--;
            }
        }

        return ans;
    }
}