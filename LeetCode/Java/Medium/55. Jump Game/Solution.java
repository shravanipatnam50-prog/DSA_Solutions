class Solution {
    public boolean canJump(int[] nums) {
        int max=nums[0];
        int idx=1;
        while(idx<nums.length)
        {
            if(max<idx) return false;
            if(max>=nums.length) return true;
            max=Math.max(max,idx+nums[idx]);
            idx++;
        }
        return true;
    }
}