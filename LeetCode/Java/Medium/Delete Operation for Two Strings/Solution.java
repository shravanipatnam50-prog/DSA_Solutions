class Solution {
    int solve(String s1, String s2, int i, int j) 
    {
        if (i == s1.length() || j == s2.length()) 
        {
            return 0;
        }
        if (s1.charAt(i) == s2.charAt(j)) 
        {
            return 1 + solve(s1, s2, i + 1, j + 1);
        }
        return Math.max
        (
            solve(s1, s2, i + 1, j),
            solve(s1, s2, i, j + 1)
        );
    }
    public int minDistance(String word1, String word2) 
    {
        int lcs = solve(word1, word2, 0, 0);
        return word1.length() + word2.length() - 2 * lcs;
    }
}