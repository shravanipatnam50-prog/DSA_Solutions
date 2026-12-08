//Brute force
/*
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
*/

//Optimal
class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] diff = new int[n+1];
        for(int i=0;i<shifts.length;i++) {
            int start = shifts[i][0];
            int end = shifts[i][1];
            int direction = shifts[i][2];
            if(direction == 1) {
                diff[start]++;
                diff[end+1]--;
            }
            else {
                diff[start]--;
                diff[end+1]++;
            }
        }
        char[] arr = s.toCharArray();
        int shift = 0;
        for(int i=0;i<n;i++) {
            shift += diff[i];
            int value = (arr[i]-'a'+shift%26+26)%26;
            arr[i] = (char)(value+'a');
        }
        return new String(arr);
    }
}