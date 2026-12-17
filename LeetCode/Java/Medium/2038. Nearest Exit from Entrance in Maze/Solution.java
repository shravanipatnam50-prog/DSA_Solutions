class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length;
        int n = maze[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{entrance[0], entrance[1]});
        maze[entrance[0]][entrance[1]] = '+';
        int steps = 0;
        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i = 0; i < size; i++) {
                int[] curr = q.poll();
                for(int[] d : dir) {
                    int newRow = curr[0] + d[0];
                    int newCol = curr[1] + d[1];
                    if(newRow >= 0 && newRow < m && newCol >= 0 && newCol < n &&
                        maze[newRow][newCol] == '.') {
                        if(newRow == 0 || newRow == m-1 ||
                           newCol == 0 || newCol == n-1) {
                            return steps + 1;
                        }
                        maze[newRow][newCol] = '+';
                        q.add(new int[]{newRow,newCol});
                    }
                }
            }
            steps++;
        }
        return -1;
    }
}
