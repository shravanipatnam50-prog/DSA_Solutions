class Solution {
    public int find(int[] nums, int idx, int sum, int target) 
    {
        if (idx == nums.length) 
        {
            if (sum == target) 
            {
                return 1;
            }
            return 0;
        }
        int positive = find(nums, idx + 1, sum + nums[idx], target);
        int negative = find(nums, idx + 1, sum - nums[idx], target);
        return positive + negative;
    }
    public int findTargetSumWays(int[] nums, int target) 
    {
        return find(nums, 0, 0, target);
    }
}