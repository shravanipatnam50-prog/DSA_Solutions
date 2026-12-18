class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int cap) 
    {
        Arrays.sort(buses);
        Arrays.sort(passengers);

        int j=0;
        int count=0;

        for(int i=0;i<buses.length;i++)
        {
            count=0;

            while(j<passengers.length && passengers[j]<=buses[i] && count<cap)
            {
                j++;
                count++;
            }
        }

        int ans;

        if(count<cap)
        {
            ans=buses[buses.length-1];
        }
        else
        {
            ans=passengers[j-1];
        }

        while(Arrays.binarySearch(passengers,ans)>=0)
        {
            ans--;
        }

        return ans;
    }
}