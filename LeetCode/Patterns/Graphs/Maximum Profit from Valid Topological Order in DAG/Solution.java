class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) 
    {
        int total=1<<n;
        int[] prerequisite=new int[n];
        for(int[] edge:edges) 
        {
            int from=edge[0];
            int to=edge[1];
            prerequisite[to] |= (1 << from);
        }
        int[] dp=new int[total];
        Arrays.fill(dp,-1);
        dp[0]=0;
        for(int mask=0;mask<total;mask++) 
        {
            if(dp[mask]==-1) 
            {
                continue;
            }
            int position=Integer.bitCount(mask)+1;
            for(int node=0;node<n;node++) 
            {
                if((mask & (1<<node)) != 0) 
                {
                    continue;
                }
                if((mask & prerequisite[node]) == prerequisite[node]) 
                {
                    int newMask=mask | (1 << node);
                    int newProfit=dp[mask]+score[node]*position;
                    dp[newMask]=Math.max(dp[newMask],newProfit);
                }
            }
        }
        return dp[total-1];
    }
}