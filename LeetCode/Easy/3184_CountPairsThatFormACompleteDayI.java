/**
 * Problem Link : https://leetcode.com/problems/count-pairs-that-form-a-complete-day-i/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int countCompleteDayPairs(int[] hours) {
        int count=0;
        for(int i=0;i<hours.length;i++)
        {
            for(int j=i+1;j<hours.length;j++)
            {
                if((hours[i]+hours[j])%24==0)
                {
                    count++;
                }
            }
        }
        return count;

        
    }
}
