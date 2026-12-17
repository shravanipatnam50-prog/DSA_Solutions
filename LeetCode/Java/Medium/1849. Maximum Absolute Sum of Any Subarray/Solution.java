//Brute force
/*
class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int max = 0;
        for(int i=0;i<nums.length;i++) {
            int sum = 0;
            for(int j=i;j<nums.length;j++) {
                sum += nums[j];
                max = Math.max(max,Math.abs(sum));
            }
        }
        return max;
    }
}
*/

/*

class Solution {
    public int maxAbsoluteSum(int[] nums) 
    {
        int max=0;
        int min=0;
        int ans=0;
        for (int i=0;i<nums.length;i++) 
        {
            max=Math.max(0,max+nums[i]);
            min=Math.min(0,min+nums[i]);
            ans=Math.max(ans,Math.max(max,-min));
        }
        return ans;
    }
} 
*/

class Solution {
    public int maxAbsoluteSum(int[] nums) 
    {
        int max=0;
        int min=0;
        int sum=0;
        for (int i=0;i<nums.length;i++) 
        {
            sum+=nums[i];
            max=Math.max(max,sum);
            min=Math.min(min,sum);
            
        }
        return max-min;
    }
} 