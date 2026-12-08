
class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        char[] arr=s.toCharArray();
        for(int i=0;i<shifts.length;i++)
        {
            int start=shifts[i][0];
            int end=shifts[i][1];
            int dir=shifts[i][2];
            for(int j=start;j<=end;j++)
            {
                if(dir == 1)
                {
                    arr[j]=(char)((arr[j]-'a'+1)%26+'a');
                }
                else
                {
                    arr[j]=(char)((arr[j]-'a'+25)%26+'a');
                }
            }
        }
        return new String(arr);
    }
}