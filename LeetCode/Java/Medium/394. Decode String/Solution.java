class Solution {
    public String decodeString(String s) {
        Stack<Integer> numStack=new Stack<>();//numStack stores numbers like 3, 2, 4.
        Stack<String> strStack=new Stack<>();//strStack stores previous strings.
        int num=0;//num collects the repetition number.
        String curr="";//curr builds the decoded string.
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                num=num*10+(ch-'0');
            }
            else if(ch=='[') 
            {
                numStack.push(num);
                strStack.push(curr);
                num=0;
                curr="";
            }
            else if(ch==']')
            {
                int count=numStack.pop();
                String prev=strStack.pop();
                for(int j=0;j<count;j++) 
                {
                    prev=prev+curr;
                }
                curr=prev;
            }
            else 
            {
                curr=curr+ch;
            }
        }
        return curr;
    }
}