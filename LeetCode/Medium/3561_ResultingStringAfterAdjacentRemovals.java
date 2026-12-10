/**
 * Problem Link : https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(sb.length()>0)
            {
                char prev=sb.charAt(sb.length()-1);
                int num=Math.abs(ch-prev);
                if(num==1 || num==25)
                {
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}
