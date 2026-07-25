class Solution {
    public int equalPairs(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int res[][]=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                res[i][j]=grid[j][i];
            }
            
        }
        int count =0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(Arrays.equals(res[i],grid[j])){
                count++;
                }
            }
        }
        return count;
    }
}