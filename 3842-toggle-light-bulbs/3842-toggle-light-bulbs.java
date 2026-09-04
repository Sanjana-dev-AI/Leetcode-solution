class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Frequency count
        for (int num : bulbs) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer> ans = new ArrayList<>();

        // Odd frequency means bulb is ON
        for (int num : map.keySet()) {
            if (map.get(num) % 2 != 0) {
                ans.add(num);
            }
        }

        // Ascending order
        Collections.sort(ans);

        return ans;
    }
} 