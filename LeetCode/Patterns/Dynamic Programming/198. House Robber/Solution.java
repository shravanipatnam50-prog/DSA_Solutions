
/*
class Solution {
    public int rob(int[] nums) {
        int odd_sum=0;
        int even_sum=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i%2 == 0)
            {
                even_sum+=nums[i];
            }
            else
            {
                odd_sum+=nums[i];
            }
        }
        return Math.max(even_sum,odd_sum);
    }
}
*/

//Approach1-> Normal recursion
/*
class Solution 
{
    public int rob(int[] nums) 
    {
        return solve(0,nums);
    }
    public int solve(int i,int[] nums)
    {
        if(i>=nums.length)
        {
            return 0;
        }
        int rob=nums[i]+solve(i+2,nums);
        int skip=solve(i+1,nums);
        return Math.max(rob, skip);
    }
}*/



import java.util.Arrays;

class Solution 
{
    public int rob(int[] nums) 
    {
        int n = nums.length;

        int dp[] = new int[n];

        Arrays.fill(dp, -1);

        return solve(0, nums, dp);
    }

    public int solve(int i, int[] nums, int[] dp)
    {
        if(i >= nums.length)
        {
            return 0;
        }

        if(dp[i] != -1)
        {
            return dp[i];
        }

        int rob = nums[i] + solve(i + 2, nums, dp);

        int skip = solve(i + 1, nums, dp);

        dp[i] = Math.max(rob, skip);

        return dp[i];
    }
}