/**
 * Problem Link : https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int minMoves(int[] nums) {
        Arrays.sort(nums);
        int max=nums[nums.length-1];
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            count+=(max-nums[i]);
        }
        return count;
        
    }
}
