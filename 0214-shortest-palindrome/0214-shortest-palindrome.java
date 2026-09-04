class Solution {
    public String shortestPalindrome(String s) {
        int n = s.length();

        if (n <= 1) {
            return s;
        }

        // Find the longest palindromic prefix using KMP
        String rev = new StringBuilder(s).reverse().toString();

        String temp = s + "#" + rev;

        int[] lps = new int[temp.length()];

        for (int i = 1; i < temp.length(); i++) {
            int j = lps[i - 1];

            while (j > 0 && temp.charAt(i) != temp.charAt(j)) {
                j = lps[j - 1];
            }

            if (temp.charAt(i) == temp.charAt(j)) {
                j++;
            }

            lps[i] = j;
        }

        // Length of longest palindromic prefix
        int len = lps[temp.length() - 1];

        // Remaining part which needs to be added
        String remaining = s.substring(len);

        // Add reverse of remaining in front
        String add = new StringBuilder(remaining)
                .reverse()
                .toString();

        return add + s;
    }
}