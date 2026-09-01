class Solution {
    public int areaOfMaxDiagonal(int[][] nums) {

        int n = nums.length;
        int m = nums[0].length;

        int maxDiagonal = 0;
        int answer = 0;

        for (int i = 0; i < n; i++) {

            int diagonal = 0;

            for (int j = 0; j < m; j++) {

                int col1 = nums[i][j];

                int res = col1 * col1;

                diagonal = diagonal + res;
            }

            int area = nums[i][0] * nums[i][1];

            // Greater diagonal
            if (diagonal > maxDiagonal) {

                maxDiagonal = diagonal;
                answer = area;
            }

            // Same diagonal -> greater area
            else if (diagonal == maxDiagonal) {

                if (area > answer) {
                    answer = area;
                }
            }
        }

        return answer;
    }
}