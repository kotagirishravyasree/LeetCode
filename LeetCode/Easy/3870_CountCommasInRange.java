/**
 * Problem Link : https://leetcode.com/problems/count-commas-in-range/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int countCommas(int n) {
        int count=0;
        if(n>=1 && n<=999)
        {
            return 0;
        }
        while(n>999)
        {
            count++;
            n--;
        }
        return count;

        
    }
}
