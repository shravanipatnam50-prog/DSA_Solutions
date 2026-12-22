class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int e[]:edges)
        {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        Queue<Integer>q=new LinkedList<>();
        boolean[] visited=new boolean[n];
        q.add(source);
        visited[source]=true;
        while(!q.isEmpty())
        {
            int node=q.poll();
            if(node == destination)
            {
                return true;
            }
            for(int x:adj.get(node))
            {
                if(!visited[x])
                {
                    visited[x]=true;
                    q.add(x);
                }
            }
        }
        return false;
    }
}

//BFS
/*
class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) 
    {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++) 
        {
            adj.add(new ArrayList<>());
        }
        for(int[] e:edges) 
        {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        Queue<Integer> q=new LinkedList<>();
        boolean[] vis=new boolean[n];
        q.add(source);
        vis[source]=true;
        while(!q.isEmpty()) 
        {
            int node = q.poll();
            if(node == destination) 
            {
                return true;
            }

            for(int x : adj.get(node)) 
            {
                if(!vis[x]) 
                {
                    vis[x] = true;
                    q.add(x);
                }
            }
        }
        return false;
    }
}
*/

/*
class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for(int[] arr : edges) {
            adj.get(arr[0]).add(arr[1]);
            adj.get(arr[1]).add(arr[0]);
        }
        boolean[] vis = new boolean[n];
        return dfs(source, destination, adj, vis);
    }
    public boolean dfs(int node, int destination,
                       ArrayList<ArrayList<Integer>> adj,
                       boolean[] vis) {

        if(node == destination) {
            return true;
        }

        vis[node] = true;

        for(int x : adj.get(node)) {
            if(!vis[x]) {
                if(dfs(x, destination, adj, vis)) {
                    return true;
                }
            }
        }

        return false;
    }
}
*/

/*
class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Add edges
        for(int[] arr : edges) {
            int u = arr[0];
            int v = arr[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // Visited array
        boolean[] visited = new boolean[n];

        // Queue
        Queue<Integer> q = new LinkedList<>();

        q.add(source);
        visited[source] = true;

        // BFS
        while(!q.isEmpty()) {

            int curr = q.poll();

            if(curr == destination) {
                return true;
            }

            for(int x : adj.get(curr)) {

                if(!visited[x]) {

                    visited[x] = true;
                    q.add(x);
                }
            }
        }

        return false;
    }
}
*/