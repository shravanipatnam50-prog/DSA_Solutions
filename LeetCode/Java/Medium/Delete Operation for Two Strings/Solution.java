class Solution {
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