import java.util.*;

class Solution {
    public int[] findOriginalArray(int[] changed) {

        int n = changed.length;

        // Length must be even
        if (n % 2 != 0)
            return new int[0];

        Arrays.sort(changed);

        HashMap<Integer, Integer> map = new HashMap<>();

        // Frequency map
        for (int num : changed) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[] ans = new int[n / 2];
        int idx = 0;

        for (int num : changed) {

            // Already used
            if (map.get(num) == 0)
                continue;

            int twice = num * 2;

            // Double not available
            if (map.getOrDefault(twice, 0) == 0)
                return new int[0];

            // Special case for 0
            if (num == 0 && map.get(num) < 2)
                return new int[0];

            ans[idx++] = num;

            map.put(num, map.get(num) - 1);
            map.put(twice, map.get(twice) - 1);
        }

        return ans;
    }
}