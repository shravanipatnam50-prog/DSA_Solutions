class Solution {
    boolean dfs(int node, int[][] graph, int[] safe) {
        // Currently in DFS path → cycle
        if(safe[node] == 1) {
            return false;
        }
        // Already confirmed safe
        if(safe[node] == 2) {
            return true;
        }
        // Mark as currently visiting
        safe[node] = 1;
        for(int neighbour : graph[node]) {
            if(!dfs(neighbour, graph, safe)) {
                return false;
            }
        }
        // All neighbours are safe
        safe[node] = 2;
        return true;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] safe = new int[n];
        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            if(dfs(i, graph, safe)) {
                ans.add(i);
            }
        }

        return ans;
    }
}