class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums) {
            set.add(i);
        }
        for (int j= 1;j<=nums.length+1; j++) {
            if (!set.contains(j)) {
                return j;
            }
        }
        return -1;
    }
}

//Brute force (TLE)
/* class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for(int i = 1; i <= n + 1; i++) 
        {
            boolean found = false;
            for(int j = 0; j < n; j++) 
            {
                if(nums[j] == i) {
                    found=true;
                    break;
                }
            }
            if(!found) 
            {
                return i;
            }
        }
        return n+1;
    }
} */