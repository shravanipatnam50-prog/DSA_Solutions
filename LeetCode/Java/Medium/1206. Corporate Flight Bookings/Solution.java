//Brute force
/*
class Solution {
    public int[] corpFlightBookings(int[][] book, int n) 
    {
        int[] arr=new int[n];

        for(int i=0;i<book.length;i++) {
            int start=book[i][0];
            int end=book[i][1];
            int seat=book[i][2];
            for(int j=start;j<=end;j++) {
                arr[j-1]+=seat;
            }
        }
        return arr;
    }
}
*/
//Optimal

class Solution {
    public int[] corpFlightBookings(int[][] book, int n) {
        int[] arr = new int[n];
        for(int i=0;i<book.length;i++) {
            int start=book[i][0];
            int end=book[i][1];
            int seat=book[i][2];
            arr[start-1]+=seat;
            if(end<n) 
            {
                arr[end]-=seat;
            }
        }
        for(int i=1;i<n;i++) 
        {
            arr[i]+=arr[i-1];
        }
        return arr;
    }
}
