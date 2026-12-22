class Solution {
    //int count=0;
    int find(int nums[],int target,int idx,int sum)
    {
        if(idx>=nums.length)
        {
            if(sum==target)
            {
                return 1;
            }
            else
            {
                return 0;
            }
        }
        return find(nums,target,idx+1,sum-nums[idx])+find(nums,target,idx+1,sum+nums[idx]);
    }
    public int findTargetSumWays(int[] nums, int target) {
        return find(nums,target,0,0);
    }
}