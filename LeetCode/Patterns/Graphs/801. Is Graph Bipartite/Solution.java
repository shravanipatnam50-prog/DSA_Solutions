class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        int[] color=new int[n];
        Arrays.fill(color,-1);
        for(int i=0;i<n;i++)
        {
            if(color[i] == -1)
            {
                Queue<Integer> q=new LinkedList<>();
                q.add(i);
                color[i]=0;
                while(!q.isEmpty())
                {
                    int node=q.poll();
                    for(int nei:graph[node])
                    {
                        if(color[nei] == -1)
                        {
                            color[nei]=1-color[node];
                            q.add(nei);
                        }
                         else if(color[nei] == color[node])
                         {
                            return false;
                         }
                    }
                }
            }
        }
        return true;
    }
}



/* class Solution {
    int color[];
    public boolean isBipartite(int[][] graph) 
    {
        int n=graph.length;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++) 
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++) 
        {
            for(int x:graph[i]) 
            {
                adj.get(i).add(x);
            }
        }
        color=new int[n];
        for(int i=0;i<n;i++) 
        {
            color[i]=-1;
        }
        for (int i=0;i<n;i++) 
        {
            if(color[i]==-1) {
                if (!dfs(i,0,adj)) {
                    return false;
                }
            }
        }
        return true;
    }
    boolean dfs(int node,int c,ArrayList<ArrayList<Integer>> adj) 
    {
        color[node]=c;
        for (int x:adj.get(node)) 
        {
            if(color[x]==-1) 
            {
                if(!dfs(x,1-c,adj)) 
                {
                    return false;
                }
            }
            else if (color[x]==color[node]) {
                return false;
            }
        }
        return true;
    }
} */


/* 
class Solution {
    int color[];
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        color = new int[n];
        for (int i = 0; i < n; i++) {
            color[i] = -1;
        }
        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!dfs(i, 0, graph)) {
                    return false;
                }
            }
        }

        return true;
    }

    boolean dfs(int node, int c, int[][] graph) {

        color[node] = c;

        for (int x : graph[node]) {

            if (color[x] == -1) {
                if (!dfs(x, 1 - c, graph)) {
                    return false;
                }
            }
            else if (color[x] == color[node]) {
                return false;
            }
        }

        return true;
    }
} */