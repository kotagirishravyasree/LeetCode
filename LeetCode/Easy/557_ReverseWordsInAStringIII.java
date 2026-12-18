/**
 * Problem Link : https://leetcode.com/problems/reverse-words-in-a-string-iii/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public String reverseWords(String s) {
        String[] ans=s.split(" ");
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<ans.length;i++)
        {
            StringBuilder strBd=new StringBuilder(ans[i]);
            sb.append(strBd.reverse().toString());
            if(i<ans.length-1)
            {
                sb.append(" ");
            }
        }
        return sb.toString();
        
    }
}
