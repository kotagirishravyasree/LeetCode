/**
 * Problem Link : https://leetcode.com/problems/minimum-average-difference/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long ans=Integer.MAX_VALUE;
        int index=Integer.MAX_VALUE;
        long[] prefix=new long[n];
        long[] suffix=new long[n];
        prefix[0]=nums[0];
        for(int i=1;i<n;i++)
        {
            prefix[i]=prefix[i-1]+nums[i];
        }
        suffix[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--)
        {
            suffix[i]=suffix[i+1]+nums[i];
        }
        long avgDiff=0;
        for(int i=0;i<n;i++)
        {
           if(i == n-1)
           {
              avgDiff = Math.abs(prefix[i] / (i+1));
           }
           else
           {
              avgDiff = Math.abs((prefix[i] / (i+1)) -
              (suffix[i+1] / (n-i-1)));
           }

          if(avgDiff < ans)
          {
            ans = avgDiff;
            index = i;
          }

        }
        return index;

        
    }
}
