class Solution {
    int[][] dp;
    int find(int[][] grid, int m, int n, int i, int j) {
        if(i >= m || j >= n) {
            return 0;
        }
        if(grid[i][j] == 1) {
            return 0;
        }
        if(i == m-1 && j == n-1) {
            return 1;
        }
        if(dp[i][j] != -1) {
            return dp[i][j];
        }
        int down = find(grid, m, n, i+1, j);
        int right = find(grid, m, n, i, j+1);
        return dp[i][j] = down + right;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        dp = new int[m][n];
        for(int[] arr : dp) {
            Arrays.fill(arr, -1);
        }
        return find(obstacleGrid, m, n, 0, 0);
    }
}