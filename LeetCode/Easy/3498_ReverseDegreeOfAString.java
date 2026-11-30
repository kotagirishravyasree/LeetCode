/**
 * Problem Link : https://leetcode.com/problems/reverse-degree-of-a-string/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int reverseDegree(String s) {
        int sum=0;
        for(int i=0;i<s.length();i++)
        {
            int diff=s.charAt(i)-'a';
            int value=(26-diff)*(i+1);
            sum+=value;

        }
        return sum;
        
    }
}
