/**
 * Problem Link : https://leetcode.com/problems/remove-outermost-parentheses/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder sb=new StringBuilder();
        int count=0;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='(')
            {
                count++;
                if(count>1)
                {
                    sb.append(s.charAt(i));
                }
            }
            else{
                count--;
                if(count>0)
                {
                    sb.append(s.charAt(i));
                }
            }
        }
        return sb.toString();
        
    }
}
