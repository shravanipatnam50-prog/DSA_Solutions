//Optimised
class Solution {
    public int expand(String s,int left,int right) {
        int count=0;
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }

    public int countSubstrings(String s) {
        int count=0;
        for(int i=0;i<s.length();i++) 
        {
            count+=expand(s,i,i);
            count+=expand(s,i,i+1);
        }
        return count;
    }
}
//Brute force
/*
class Solution {
    public int countSubstrings(String s) {
        int count=0;
        for(int i=0;i<s.length();i++) 
        {
            for(int j=i;j<s.length();j++) 
            {
                String sub=s.substring(i,j+1);
                if(checkPalindrome(sub)) 
                {
                    count++;
                }
            }
        }
        return count;
    }
    public boolean checkPalindrome(String s) 
    {
        int left=0;
        int right=s.length()-1;
        while(left<right)
        {
            if(s.charAt(left)!=s.charAt(right)) 
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
*/