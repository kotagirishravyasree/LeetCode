/**
 * Problem Link : https://leetcode.com/problems/find-closest-number-to-zero/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int findClosestNumber(int[] nums) {
        int min=Integer.MAX_VALUE;
        int value=0;
        for(int i=0;i<nums.length;i++)
        {
            int diff=Math.abs(nums[i])-0;
            if(diff<min)
            {
                min=diff;
                value=nums[i];
            }
            else if(diff==min)
            {
                value=Math.max(value,nums[i]);
            }
        }
        return value;

        
    }
}
