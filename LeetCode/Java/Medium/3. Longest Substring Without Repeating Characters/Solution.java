//Using HashSet 
/*class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int right=0;
        int max=0;
        HashSet<Character> hs=new HashSet<>();
        while(right<s.length())
        {
            if(!hs.contains(s.charAt(right)))
            {
                hs.add(s.charAt(right));
                max=Math.max(max,right-left+1);
                right++;
            }
            else
            {
                while(hs.contains(s.charAt(right)))
                {
                    hs.remove(s.charAt(left));
                    left++;
                }
            }
        }
        return max;
    }
}
*/
//one way of solving
/*
class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int i = 0;
        int max = 0;
        for (int j = 0; j < s.length(); j++) {
            while (set.contains(s.charAt(j))) {
                set.remove(s.charAt(i));
                i++;
            }
            set.add(s.charAt(j));
            max = Math.max(max, j - i + 1);
        }
        return max;
    }
}*/


class Solution {
    public int lengthOfLongestSubstring(String s) 
    {
        int left = 0;
        int max = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int right = 0; right < s.length(); right++) 
        {
            char ch = s.charAt(right);
            if(map.containsKey(ch)) 
            {
                left = Math.max(left, map.get(ch) + 1);
            }
            map.put(ch, right);
            max = Math.max(max, right - left + 1);
        }
        return max;
    }
}