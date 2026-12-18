/*
class Solution {
    public String removeDuplicates(String s) {
        for(int i=0; i<s.length()-1; i++)
        {
            if(s.charAt(i) == s.charAt(i+1))
            {
                s = s.substring(0, i)+s.substring(i + 2);
                i = -1;
            }
        }
        return s;
    }
}*/

class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!st.isEmpty() && st.peek() == ch) {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        String ans = "";
        while (!st.isEmpty()) {
            ans = st.pop() + ans;
        }
        return ans;
    }
}