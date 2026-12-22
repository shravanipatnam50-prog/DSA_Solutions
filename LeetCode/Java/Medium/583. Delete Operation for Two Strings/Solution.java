/* class Solution {
    int ans = Integer.MAX_VALUE;
    void solve(String s1, String s2, int i, int j, int count) {
        if (i >= s1.length()) 
        {
            ans = Math.min(ans, count + s2.length() - j);
            return;
        }
        if (j >= s2.length()) 
        {
            ans = Math.min(ans, count + s1.length() - i);
            return;
        }
        if (s1.charAt(i) != s2.charAt(j)) 
        {
            // Delete from s1
            solve(s1, s2, i + 1, j, count + 1);
            // Delete from s2
            solve(s1, s2, i, j + 1, count + 1);
        } 
        else 
        {
            solve(s1, s2, i + 1, j + 1, count);
        }
    }
    public int minDistance(String word1, String word2) {
        ans = Integer.MAX_VALUE;
        solve(word1, word2, 0, 0, 0);
        return ans;
    }
} 


/*
class Solution {
    int solve(String s1, String s2, int i, int j, int dp[][]) {
        if (i >= s1.length()) {
            return s2.length() - j;
        }
        if (j >= s2.length()) {
            return s1.length() - i;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        if (s1.charAt(i) != s2.charAt(j)) {
            int delete1 = 1 + solve(s1, s2, i + 1, j, dp);
            int delete2 = 1 + solve(s1, s2, i, j + 1, dp);
            return dp[i][j] = Math.min(delete1, delete2);
        } 
        else {
            return dp[i][j] = solve(s1, s2, i + 1, j + 1, dp);
        }
    }
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int dp[][] = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        return solve(word1, word2, 0, 0, dp);
    }
}*/ */

class Solution {
    public int minDistance(String word1, String word2) {

        int n = word1.length();
        int m = word2.length();

        int dp[][] = new int[n + 1][m + 1];

        // If word2 is empty, delete all characters from word1
        for (int i = 0; i <= n; i++) {
            dp[i][0] = i;
        }

        // If word1 is empty, delete all characters from word2
        for (int j = 0; j <= m; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {

                    dp[i][j] = dp[i - 1][j - 1];

                } else {

                    int delete1 = 1 + dp[i - 1][j];
                    int delete2 = 1 + dp[i][j - 1];

                    dp[i][j] = Math.min(delete1, delete2);
                }
            }
        }

        return dp[n][m];
    }
}