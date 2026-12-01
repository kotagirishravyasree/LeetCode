/**
 * Problem Link : https://leetcode.com/problems/remove-one-element-to-make-the-array-strictly-increasing/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public boolean canBeIncreasing(int[] nums) {
        int count = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i - 1] >= nums[i]) {
                count++;
                if (count > 1) return false;

                if (i > 1 && nums[i - 2] >= nums[i]) {
                    nums[i] = nums[i - 1];
                }
            }
        }

        return true;
    }
}

