
class Solution {
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n = img1.length;

        // Store coordinates of all 1s in img1 and img2
        java.util.List<int[]> ones1 = new java.util.ArrayList<>();
        java.util.List<int[]> ones2 = new java.util.ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (img1[i][j] == 1) {
                    ones1.add(new int[]{i, j});
                }

                if (img2[i][j] == 1) {
                    ones2.add(new int[]{i, j});
                }
            }
        }

        java.util.HashMap<String, Integer> map = new java.util.HashMap<>();

        int ans = 0;

        // Compare every 1 in img1 with every 1 in img2
        for (int[] a : ones1) {
            for (int[] b : ones2) {

                // Translation required to move a onto b
                int dx = b[0] - a[0];
                int dy = b[1] - a[1];

                String key = dx + "," + dy;

                int count = map.getOrDefault(key, 0) + 1;
                map.put(key, count);

                ans = Math.max(ans, count);
            }
        }

        return ans;
    }
}
