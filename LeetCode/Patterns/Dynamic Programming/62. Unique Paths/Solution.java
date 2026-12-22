class Solution {
    int dp[][];
    int find(int m,int n,int i,int j)
    {
        if(i == m-1 && j == n-1) return 1;
        if(i>=m || j>=n) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int down=find(m,n,i+1,j);
        int right=find(m,n,i,j+1);
        return dp[i][j]=down+right;  
    }
    public int uniquePaths(int m, int n) {
        dp=new int[m][n];
        for(int arr[]:dp)
        Arrays.fill(arr,-1);
        return find(m,n,0,0);
    }
}