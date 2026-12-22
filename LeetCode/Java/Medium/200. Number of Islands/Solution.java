class Solution {
    public int numIslands(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for(int i = 0; i < m; i++) {

            for(int j = 0; j < n; j++) {

                if(grid[i][j] == '1') {

                    count++;

                    Queue<int[]> q = new LinkedList<>();

                    q.add(new int[]{i, j});

                    grid[i][j] = '0';

                    while(!q.isEmpty()) {

                        int[] cell = q.poll();

                        int row = cell[0];
                        int col = cell[1];

                        for(int k = 0; k < 4; k++) {

                            int newRow = row + dr[k];
                            int newCol = col + dc[k];

                            if(newRow >= 0 && newRow < m &&
                               newCol >= 0 && newCol < n &&
                               grid[newRow][newCol] == '1') {

                                grid[newRow][newCol] = '0';

                                q.add(new int[]{newRow, newCol});
                            }
                        }
                    }
                }
            }
        }

        return count;
    }
}