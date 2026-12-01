/**
 * Problem Link : https://leetcode.com/problems/neither-minimum-nor-maximum/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int findNonMinOrMax(int[] nums) {
        if(nums.length<=2)
        {
            return -1;
        }
        Arrays.sort(nums);
        return nums[1];
        
    }
}
