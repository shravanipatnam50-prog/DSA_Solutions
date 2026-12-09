class Solution {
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
}