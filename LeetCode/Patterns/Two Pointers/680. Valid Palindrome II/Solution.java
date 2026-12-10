class Solution {
    public boolean validPalindrome(String s) 
    {
        int i=0;
        int j=s.length()-1;
        while (i<j) 
        {
            if (s.charAt(i)==s.charAt(j)) 
            {
                i++;
                j--;
            }
            else 
            {
                return isPalindrome(s,i+1,j) || isPalindrome(s,i,j-1);
            }
        }
        return true;
    }
    public boolean isPalindrome(String s,int i,int j) 
    {
        while (i<j) 
        {
            if (s.charAt(i)!=s.charAt(j)) 
            {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}


//Brute force
/*
 class Solution {

    public boolean checkPalindrome(String s) {
        int left=0;
        int right=s.length()-1;

        while(left<right) {
            if(s.charAt(left)!=s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public boolean validPalindrome(String s) {
        if(checkPalindrome(s)) {
            return true;
        }

        for(int i=0;i<s.length();i++) {
            String sub=s.substring(0,i)+s.substring(i+1);

            if(checkPalindrome(sub)) {
                return true;
            }
        }

        return false;
    }
}
*/