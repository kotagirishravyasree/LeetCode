/**
 * Problem Link : https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int smallestIndex(int[] nums) {
        for(int i=0;i<nums.length;i++)
        {
            int n=nums[i];
            int sum=0;
            while(n!=0)
            {
                int ld=n%10;
                sum+=ld;
                n=n/10;
            }
            if(sum==i)
            {
                return i;
            }
        }
        return -1;

        
    }
}
