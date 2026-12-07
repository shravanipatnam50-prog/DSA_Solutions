class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total=0;
        int max_sum=nums[0];
        int max=0;
        int min_sum=nums[0];
        int min=0;
        for(int i=0;i<nums.length;i++)
        {
            total+=nums[i];
            max=Math.max(nums[i],max+nums[i]);
            max_sum=Math.max(max_sum,max);
            min=Math.min(nums[i],min+nums[i]);
            min_sum=Math.min(min_sum,min);
        }
        if(max_sum<0)
        {
            return max_sum;
        }
        return Math.max(max_sum, total-min_sum);
    }
}
