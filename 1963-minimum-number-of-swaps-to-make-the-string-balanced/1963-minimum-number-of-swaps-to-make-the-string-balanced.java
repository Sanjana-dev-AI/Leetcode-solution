class Solution {
    public int minSwaps(String s) {
        int size = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '[') {
                size++;
            } else if (size > 0) {   
                size--;
            }
        }

        int minswap = (size + 1) / 2;
        return minswap;
    }
}