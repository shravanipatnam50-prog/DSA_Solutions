
class Solution {
    public int orangesRotting(int[][] grid) {
        int fresh = 0;
        int min = 0;
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 2) {
                    q.add(new int[]{i,j});
                }
                if(grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        int dir[][] = {{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty() && fresh > 0) {
            int size = q.size();
            for(int i = 0; i < size; i++) {
                int[] curr = q.poll();
                for(int darr[] : dir)//Take each direction from the dir array, one by one.darr is just a temporary variable that holds one direction at a time.
                {
                    int new_i = curr[0] + darr[0];
                    int new_j = curr[1] + darr[1];
                    if(new_i >= 0 && new_i < n &&
                       new_j >= 0 && new_j < m &&
                       grid[new_i][new_j] == 1) //So this loop runs four times for every rotten orange.
                       {
                        grid[new_i][new_j] = 2;
                        fresh--;
                        q.add(new int[]{new_i,new_j});
                    }
                }
            }
            min++;
        }
        if(fresh > 0) return -1;
        return min;
    }
}
