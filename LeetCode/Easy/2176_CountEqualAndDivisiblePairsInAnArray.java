/**
 * Problem Link : https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int countPairs(int[] nums, int k) {
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]==nums[j] && (i*j)%k==0)
                {
                    count++;
                }
            }
        }
        return count;
        
    }
}
