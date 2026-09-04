
class Solution {
    public int[] minDistinctFreqPair(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Frequency count
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int x = -1;
        int y = -1;

        // Smallest x and smallest y find karo
        for (int i : nums) {
            for (int j : nums) {
                if (i < j && map.get(i) != map.get(j)) {

                    if (x == -1 || i < x || (i == x && j < y)) {
                        x = i;
                        y = j;
                    }
                }
            }
        }

        return new int[]{x, y};
    }
}