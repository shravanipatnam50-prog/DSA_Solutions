/* class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] arr = new int[1001];
        for(int i=0;i<trips.length;i++) 
        {
            int passengers=trips[i][0];
            int from=trips[i][1];
            int to=trips[i][2];
            for(int j=from;j<to;j++) 
            {
                arr[j]+=passengers;
            }
        }
        for(int i=0;i<1001;i++) 
        {
            if(arr[i]>capacity) 
            {
                return false;
            }
        }
        return true;
    }
} */


class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff = new int[1001];
        // Step 1: Apply difference array updates
        for (int i = 0; i < trips.length; i++) {
            int passengers = trips[i][0];
            int start = trips[i][1];
            int end = trips[i][2];
            diff[start] += passengers;
            diff[end] -= passengers;
        }
        // Step 2: Calculate prefix sum
        int count = 0;
        for (int i = 0; i < 1001; i++) {
            count += diff[i];
            if (count > capacity) 
            {
                return false;
            }
        }
        return true;
    }
}
