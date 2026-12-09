/* class Solution {
    public String reverseWords(String s) {
        String ans = "";
        int i = s.length() - 1;
        while(i >= 0) {
            while(i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            if(i < 0) {
                break;
            }

            int end = i;

            while(i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            int start = i + 1;

            String word = s.substring(start, end + 1);

            if(ans.length() == 0) {
                ans = word;
            } else {
                ans = ans + " " + word;
            }
        }

        return ans;
    }
} */

class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String[] ss=s.split("\\s+");
        int i=0;
        int j=ss.length-1;
        while(i<j) 
        {
            String temp=ss[i];
            ss[i]=ss[j];
            ss[j]=temp;
            i++;
            j--;
        }
        return String.join(" ",ss);
    }
}