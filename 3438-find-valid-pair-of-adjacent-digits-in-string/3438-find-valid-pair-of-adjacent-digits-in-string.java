class Solution {
    public String findValidPair(String s) {
        int[] freq = new int[10];

        // Frequency count
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            freq[digit]++;
        }

        // Check adjacent pairs
        for (int i = 0; i < s.length() - 1; i++) {
            int first = s.charAt(i) - '0';
            int second = s.charAt(i + 1) - '0';

            if (first != second &&
                freq[first] == first &&
                freq[second] == second) {

                return "" + first + second;
            }
        }

        return "";
    }
}