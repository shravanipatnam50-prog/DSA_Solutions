class Solution {
    public int[] pivotArray(int[] nums, int pivot) {

        ArrayList<Integer> smaller = new ArrayList<>();
        ArrayList<Integer> equal = new ArrayList<>();
        ArrayList<Integer> greater = new ArrayList<>();

        // Step 1: Separate elements
        for (int x : nums) {

            if (x < pivot) {
                smaller.add(x);
            }

            else if (x == pivot) {
                equal.add(x);
            }

            else {
                greater.add(x);
            }
        }

        // Step 2: Combine all groups
        int index = 0;

        for (int x : smaller) {
            nums[index++] = x;
        }

        for (int x : equal) {
            nums[index++] = x;
        }

        for (int x : greater) {
            nums[index++] = x;
        }

        return nums;
    }
}