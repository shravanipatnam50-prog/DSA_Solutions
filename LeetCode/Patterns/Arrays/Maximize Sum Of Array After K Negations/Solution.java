class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i:nums)
        {
            pq.add(i);
        }
        while(k>0)
        {
            int num=pq.poll();
            pq.add(num*(-1));
            k--;
        }
        int sum=0;
        while(!pq.isEmpty())
        {
            sum+=pq.poll();
        }
        return sum;
    }
}