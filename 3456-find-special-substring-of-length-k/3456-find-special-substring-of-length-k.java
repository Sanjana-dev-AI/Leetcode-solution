class Solution {
    public boolean hasSpecialSubstring(String s, int k) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int count = 1;

            while (i + count < s.length() && s.charAt(i + count) == ch) {
                count++;
            }

            if (count == k) {
                // Check character before
                if (i > 0 && s.charAt(i - 1) == ch) {
                    continue;
                }

                // Check character after
                if (i + count < s.length() && s.charAt(i + count) == ch) {
                    continue;
                }

                return true;
            }
        }

        return false;
    }
}