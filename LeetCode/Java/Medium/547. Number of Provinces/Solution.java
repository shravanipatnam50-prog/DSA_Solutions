/* class Solution {
    public int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;

        // Step 1: Create adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 2: Convert matrix into adjacency list
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {

                if(isConnected[i][j] == 1 && i != j) {
                    adj.get(i).add(j);
                }
            }
        }

        // Step 3: BFS
        boolean[] visited = new boolean[n];
        int count = 0;

        for(int i = 0; i < n; i++) {

            if(!visited[i]) {

                count++;

                Queue<Integer> q = new LinkedList<>();

                q.add(i);
                visited[i] = true;

                while(!q.isEmpty()) {

                    int node = q.poll();

                    for(int j = 0; j < adj.get(node).size(); j++) {

                        int neighbour = adj.get(node).get(j);

                        if(!visited[neighbour]) {

                            visited[neighbour] = true;
                            q.add(neighbour);
                        }
                    }
                }
            }
        }

        return count;
    }
} */

/*
class Solution {
    public int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;

        boolean[] visited = new boolean[n];

        int count = 0;

        for(int i = 0; i < n; i++) {

            if(!visited[i]) {

                count++;

                Queue<Integer> q = new LinkedList<>();

                q.add(i);
                visited[i] = true;

                while(!q.isEmpty()) {

                    int node = q.poll();

                    for(int j = 0; j < n; j++) {

                        if(isConnected[node][j] == 1 && !visited[j]) {

                            visited[j] = true;
                            q.add(j);
                        }
                    }
                }
            }
        }

        return count;
    }
}*/


class Solution {

    void dfs(int node, int[][] isConnected, boolean[] visited) {

        visited[node] = true;

        for(int j = 0; j < isConnected.length; j++) {

            if(isConnected[node][j] == 1 && !visited[j]) {

                dfs(j, isConnected, visited);
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;

        boolean[] visited = new boolean[n];

        int count = 0;

        for(int i = 0; i < n; i++) {

            if(!visited[i]) {

                count++;

                dfs(i, isConnected, visited);
            }
        }

        return count;
    }
}