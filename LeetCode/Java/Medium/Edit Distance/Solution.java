/* 
class Solution {

    int solve(String s1, String s2, int i, int j) {

        // word1 is finished: insert remaining characters of word2
        if (i == s1.length()) {
            return s2.length() - j;
        }

        // word2 is finished: delete remaining characters of word1
        if (j == s2.length()) {
            return s1.length() - i;
        }

        // Characters match
        if (s1.charAt(i) == s2.charAt(j)) {
            return solve(s1, s2, i + 1, j + 1);
        }

        // Operation 1: Insert
        int insert = 1 + solve(s1, s2, i, j + 1);

        // Operation 2: Delete
        int delete = 1 + solve(s1, s2, i + 1, j);

        // Operation 3: Replace
        int replace = 1 + solve(s1, s2, i + 1, j + 1);

        return Math.min(insert, Math.min(delete, replace));
    }

    public int minDistance(String word1, String word2) {
        return solve(word1, word2, 0, 0);
    }
}
 */