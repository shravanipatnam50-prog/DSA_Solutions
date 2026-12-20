class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;
        long sum = 0;

        for(int i = 0; i < n; i++) {

            int min = nums[i];
            int max = nums[i];

            for(int j = i; j < n; j++) {

                if(nums[j] < min) {
                    min = nums[j];
                }

                if(nums[j] > max) {
                    max = nums[j];
                }

                sum += max - min;
            }
        }

        return sum;
    }
}