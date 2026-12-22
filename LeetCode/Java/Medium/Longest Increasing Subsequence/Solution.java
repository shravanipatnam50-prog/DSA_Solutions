/* class Solution {
    public int lengthOfLIS(int[] nums) {
        int max=0;
        for(int i=0;i<nums.length;i++)
        {
            int count=0;
            for(int j=1;j<nums.length;j++)
            {
                if(nums[j]>nums[i])
                {
                    count++;
                }
            }
            if(count>max)
            {
                max=count;
            }
            System.out.println(count);
        }
        return max;
    }
} */