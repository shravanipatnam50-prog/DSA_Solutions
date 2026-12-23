class Solution {

    public boolean validPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (s.charAt(left) == s.charAt(right)) {

                left++;
                right--;

            } else {

                return isPalindrome(s, left + 1, right)
                    || isPalindrome(s, left, right - 1);
            }
        }

        return true;
    }

    public boolean isPalindrome(String s, int left, int right) {

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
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