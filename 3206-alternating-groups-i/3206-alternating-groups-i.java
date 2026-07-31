class Solution {
    public int numberOfAlternatingGroups(int[] colors) {

        int count = 0;

        for (int i = 0; i < colors.length; i++) {

            int left = (i - 1 + colors.length) % colors.length;
            int right = (i + 1) % colors.length;

            if (colors[i] != colors[left] && colors[i] != colors[right]) {
                count++;
            }
        }

        return count;
    }
}