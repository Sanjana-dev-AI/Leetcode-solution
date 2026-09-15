
class Solution {
    public String firstPalindrome(String[] words) {

        for (int i = 0; i < words.length; i++) {
            String arr = words[i];

            int start = 0;
            int end = arr.length() - 1;

            while (start < end) {
                if (arr.charAt(start) != arr.charAt(end)) {
                    break;
                }

                start++;
                end--;
            }

            if (start >= end) {
                return words[i];
            }
        }

        return "";
    }
}

