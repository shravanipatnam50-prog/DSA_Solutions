class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int max=0;
        int i=0;
        int j=nums.length-1;
        int sum;
        while(i<j)
        {
            sum=nums[i]+nums[j];
            if(sum>max)
            {
                max=sum;
            }
            i++;
            j--;
        }
        return max;
    }
}