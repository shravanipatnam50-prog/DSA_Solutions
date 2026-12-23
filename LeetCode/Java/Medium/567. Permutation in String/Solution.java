import java.util.*;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        if (n > m) {
            return false;
        }
        int[] count1 = new int[26];
        int[] count2 = new int[26];
        // Count characters of s1 and first window
        for (int i = 0; i < n; i++) {
            count1[s1.charAt(i) - 'a']++;
            count2[s2.charAt(i) - 'a']++;
        }
        if (Arrays.equals(count1, count2)) {
            return true;
        }
        // Slide the window
        for (int i = n; i < m; i++) {
            // Add new character
            count2[s2.charAt(i) - 'a']++;
            // Remove old character
            count2[s2.charAt(i - n) - 'a']--;
            if (Arrays.equals(count1, count2)) {
                return true;
            }
        }
        return false;
    }
}