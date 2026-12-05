//brute force
/*
class Solution {
    public String resultingString(String s) {
        boolean found=true;
        while(found)
        {
            found=false;
            for(int i=0;i<s.length()-1;i++)
            {
                int diff=Math.abs(s.charAt(i)-s.charAt(i+1));
                if(diff == 1 || diff == 25)
                {
                    s=s.substring(0,i)+s.substring(i+2);
                    found=true;
                    break;
                }    
            }
        }
        return s;
    }
}
*/

class Solution {
    public String resultingString(String s) 
    {
        char[] stack=new char[s.length()];
        int top=-1;
        for(int i=0;i<s.length();i++) 
        {
            char ch=s.charAt(i);
            if(top==-1) 
            {
                stack[++top]=ch;
            }
            else 
            {
                int diff=Math.abs(stack[top]-ch);
                if(diff == 1 || diff == 25) 
                {
                    top--;
                }
                else 
                {
                    stack[++top]=ch;
                }
            }
        }
        return new String(stack,0,top+1);
    }
}
