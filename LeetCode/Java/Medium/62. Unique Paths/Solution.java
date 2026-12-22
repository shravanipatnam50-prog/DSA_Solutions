class Solution {
    //int dp[];
    int find(int m,int n,int i,int j)
    {
        if(i == m-1 && j == n-1) return 1;
        if(i>=m || j>=n) return 0;
        int down=find(m,n,i+1,j);
        int right=find(m,n,i,j+1);
        return down+right;  
    }
    public int uniquePaths(int m, int n) {
        return find(m,n,0,0);
    }
}