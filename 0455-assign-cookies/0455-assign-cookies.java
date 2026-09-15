
class Solution {
    public int findContentChildren(int[] g, int[] s) {

        int i = 0;
        int j = 0;
        int n = g.length;
        int m = s.length;
        int count = 0;

        if (n == 0 || m == 0) {
            return 0;
        }

        Arrays.sort(g);
        Arrays.sort(s);

        while (i < n && j < m) {

            if (g[i] <= s[j]) {
                i++;
                count++;
            }

            j++;
        }

        return count;
    }
}

