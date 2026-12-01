/**
 * Problem Link : https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int maxDepth(String s) {
        int count=0;
        int secCount=0;

        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='(')
            {
                count++;
            }
            else if(s.charAt(i)==')'){
                secCount=Math.max(secCount,count);
                count=count-1;
            }
        }
        return secCount;
        
    }
}
