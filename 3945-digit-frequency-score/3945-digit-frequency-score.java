import java.util.HashMap;

class Solution {
    public int digitFrequencyScore(int n) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;

        String s = String.valueOf(n);

        // Frequency count
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - '0';

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // digit * frequency
        for (int key : map.keySet()) {
            int value = map.get(key);

            int ans = key * value;

            sum = sum + ans;
        }

        return sum;
    }
}