/**
 * Problem Link : https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.length;i++)
        {
            if(i<s.length())
            if(s.contains(words[i]))
            {
                sb.append(words[i]);
            }
            else{
                break;
            }
        }
        if(sb.toString().equals(s))
        {
            return true;
        }
        return false;
    }
}
