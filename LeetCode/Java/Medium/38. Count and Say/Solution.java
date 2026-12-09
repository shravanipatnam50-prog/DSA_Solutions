class Solution {
    public String countAndSay(int n) {
        if(n == 1) return "1";
        String s = "1";
        for(int i = 1; i < n; i++) {
            int left = 0;
            int right = 0;
            int count = 0;
            String ans = "";
            while(right < s.length()) {
                if(s.charAt(right) == s.charAt(left)) {
                    right++;
                    count++;
                }
                else {
                    ans = ans + count + s.charAt(left);
                    count = 0;
                    left = right;
                }
            }
            ans = ans + count + s.charAt(left);
            s = ans;
        }
        return s;
    }
}


/* class Solution {
    public String countAndSay(int n) 
    {
        String prev = "1";
        for(int i = 1; i < n; i++) 
        {
            int l = 0;
            int r = 0;
            String ans = "";
            while(r < prev.length()) 
            {
                int c = 0;
                while(r < prev.length() && prev.charAt(l) == prev.charAt(r)) 
                {
                    c++;
                    r++;
                }
                ans = ans + c + prev.charAt(l);
                l = r;
            }
            prev = ans;
        }
        return prev;
    }
} */