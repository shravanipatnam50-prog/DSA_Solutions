class Solution {
    public void rotate(int[] nums, int k) {
        k = k % nums.length;
        int left=0;
        int right=nums.length-1;
        while(left<right)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
        left=0;
        right=k-1;
        while(left<right)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
        left=k;
        right=nums.length-1;
        while(left<right)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
} 

/* class Solution {
    public void rotate(int[] nums, int k) {
        k=k%nums.length;

        for(int left=0,right=nums.length-1;left<right;left++,right--)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
        }

        for(int left=0,right=k-1;left<right;left++,right--)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
        }

        for(int left=k,right=nums.length-1;left<right;left++,right--)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
        }
    }
} */


//Brute force
/*
class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        for(int i=0;i<k;i++)
        {
            int temp=nums[n-1];
            for(int j=n-1;j>0;j--)
            {
                nums[j]=nums[j-1];
            }
            nums[0]=temp;
        }
    }
}
*/