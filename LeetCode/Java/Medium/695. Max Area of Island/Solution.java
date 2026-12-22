/* class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int maxArea = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int area = dfs(grid, i, j);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }

    public int dfs(int[][] grid, int i, int j) {
        // 1. Check invalid positions and water
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0) 
        {
            return 0;
        }
        // 2. Mark current land as visited
        grid[i][j] = 0;
        // 3. Count current cell
        int area = 1;
        // 4. Visit four directions
        area += dfs(grid, i - 1, j);
        area += dfs(grid, i + 1, j);
        area += dfs(grid, i, j - 1);
        area += dfs(grid, i, j + 1);
        return area;
    }
} */

class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int maxArea = 0;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for(int i = 0; i < m; i++) {

            for(int j = 0; j < n; j++) {

                if(grid[i][j] == 1) {

                    Queue<int[]> q = new LinkedList<>();

                    q.add(new int[]{i, j});
                    grid[i][j] = 0;

                    int area = 0;

                    while(!q.isEmpty()) {

                        int[] cell = q.poll();

                        int row = cell[0];
                        int col = cell[1];

                        area++;

                        for(int k = 0; k < 4; k++) {

                            int newRow = row + dr[k];
                            int newCol = col + dc[k];

                            if(newRow >= 0 && newRow < m &&
                               newCol >= 0 && newCol < n &&
                               grid[newRow][newCol] == 1) {

                                grid[newRow][newCol] = 0;

                                q.add(new int[]{newRow, newCol});
                            }
                        }
                    }

                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }
}