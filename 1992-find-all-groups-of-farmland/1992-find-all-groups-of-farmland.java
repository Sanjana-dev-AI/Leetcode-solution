
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        List<int[]> ans = new ArrayList<>();

        int n = land.length;
        int m = land[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (land[i][j] == 1) {

                    int r1 = i;
                    int c1 = j;
                    int r2 = i;
                    int c2 = j;

                    // Down: find bottom row
                    while (r2 + 1 < n && land[r2 + 1][j] == 1) {
                        r2++;
                    }

                    // Right: find right column
                    while (c2 + 1 < m && land[i][c2 + 1] == 1) {
                        c2++;
                    }

                    ans.add(new int[]{r1, c1, r2, c2});

                    // Mark visited cells
                    for (int r = r1; r <= r2; r++) {
                        for (int c = c1; c <= c2; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
