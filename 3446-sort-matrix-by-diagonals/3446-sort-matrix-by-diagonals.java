import java.util.*;

class Solution {
    public int[][] sortMatrix(int[][] grid) {

        int n = grid.length;

        // Bottom-left + main diagonal (Descending)
        for (int row = 0; row < n; row++) {

            List<Integer> list = new ArrayList<>();

            int i = row;
            int j = 0;

            while (i < n && j < n) {
                list.add(grid[i][j]);
                i++;
                j++;
            }

            list.sort(Collections.reverseOrder());

            i = row;
            j = 0;

            int idx = 0;

            while (i < n && j < n) {
                grid[i][j] = list.get(idx++);
                i++;
                j++;
            }
        }

        // Top-right diagonals (Ascending)
        for (int col = 1; col < n; col++) {

            List<Integer> list = new ArrayList<>();

            int i = 0;
            int j = col;

            while (i < n && j < n) {
                list.add(grid[i][j]);
                i++;
                j++;
            }

            Collections.sort(list);

            i = 0;
            j = col;

            int idx = 0;

            while (i < n && j < n) {
                grid[i][j] = list.get(idx++);
                i++;
                j++;
            }
        }

        return grid;
    }
}