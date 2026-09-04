import java.util.*;

class Solution {
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {

        List<Integer> aIndex = new ArrayList<>();
        List<Integer> bIndex = new ArrayList<>();

        // Find all starting indices of a
        for (int i = 0; i <= s.length() - a.length(); i++) {
            if (s.substring(i, i + a.length()).equals(a)) {
                aIndex.add(i);
            }
        }

        // Find all starting indices of b
        for (int i = 0; i <= s.length() - b.length(); i++) {
            if (s.substring(i, i + b.length()).equals(b)) {
                bIndex.add(i);
            }
        }

        List<Integer> ans = new ArrayList<>();

        // Check every index of a
        for (int i : aIndex) {

            // Check every index of b
            for (int j : bIndex) {

                if (Math.abs(i - j) <= k) {
                    ans.add(i);
                    break;
                }

                // Since bIndex is sorted, no need to continue
                if (j > i + k) {
                    break;
                }
            }
        }

        return ans;
    }
}