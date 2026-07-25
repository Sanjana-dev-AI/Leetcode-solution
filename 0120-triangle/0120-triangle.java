class Solution {
    public int minimumTotal(List<List<Integer>> t) {
        int n = t.size();

        List<Integer> dp = new ArrayList<>(t.get(n - 1));

        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j < t.get(i).size(); j++) {
                int current = Math.min(dp.get(j), dp.get(j + 1)) + t.get(i).get(j);
                dp.set(j, current);
            }
        }

        return dp.get(0);
    }
}