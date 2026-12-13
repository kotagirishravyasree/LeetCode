/**
 * Problem Link : https://leetcode.com/problems/replace-all-digits-with-characters/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=1;i<s.length();i=i+2)
        {
            int num=s.charAt(i)-'0';
            char ch=(char)(s.charAt(i-1)+num);
            sb.setCharAt(i,ch); 
        }
        return sb.toString();
    }
}
