class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        int n=s.length();
        String s1="";
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)>='0' && s.charAt(i)<'9')
            {
                s1=s1+s.charAt(i);
            }
            else if(s.charAt(i)>='a' && s.charAt(i)<'z')
            {
                s1=s1+s.charAt(i);
            }
           
        }
        System.out.println(s1);
        int j=s1.length()-1;
        
        for(int i=0;i<s1.length();i++)
        {
            if(s1.charAt(i)!=s1.charAt(j))
            {
                return false;
                
            }
            j--;
        }
        return true;
    }
}