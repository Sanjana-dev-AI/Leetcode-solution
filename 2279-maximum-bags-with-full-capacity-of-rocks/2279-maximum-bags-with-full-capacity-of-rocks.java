import java.util.*;

class Solution {
    public int maximumBags(int[] c, int[] r, int add) {
        List<Integer> diff = new ArrayList<>();
        int count = 0;
        int n = c.length;

        for (int i = 0; i < n; i++) {
            diff.add(c[i] - r[i]);
        }

        Collections.sort(diff);

        for (int i = 0; i < n; i++) {
            if (diff.get(i) <= add) {
                add -= diff.get(i);
                count++;
            } else {
                break;
            }
        }

        return count;
    }
}