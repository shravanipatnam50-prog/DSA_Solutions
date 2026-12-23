/* class Solution {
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
} */

import java.util.*;

class Solution {
    public int[] pivotArray(int[] nums, int pivot) {

        ArrayList<Integer> smaller = new ArrayList<>();
        ArrayList<Integer> equal = new ArrayList<>();
        ArrayList<Integer> greater = new ArrayList<>();

        // Step 1: Separate elements
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] < pivot) {
                smaller.add(nums[i]);
            }
            else if (nums[i] == pivot) {
                equal.add(nums[i]);
            }
            else {
                greater.add(nums[i]);
            }
        }

        // Step 2: Combine smaller elements
        int index = 0;

        for (int i = 0; i < smaller.size(); i++) {
            nums[index] = smaller.get(i);
            index++;
        }

        // Step 3: Combine equal elements
        for (int i = 0; i < equal.size(); i++) {
            nums[index] = equal.get(i);
            index++;
        }

        // Step 4: Combine greater elements
        for (int i = 0; i < greater.size(); i++) {
            nums[index] = greater.get(i);
            index++;
        }

        return nums;
    }
}