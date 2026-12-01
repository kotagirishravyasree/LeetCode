/**
 * Problem Link : https://leetcode.com/problems/excel-sheet-column-title/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public String convertToTitle(int columnNumber) {
       StringBuilder sb=new StringBuilder();
       while(columnNumber!=0)
       {
           columnNumber-=1;
           int rem=columnNumber%26;
           sb.append((char)('A'+rem));
           columnNumber/=26;
        }
        sb.reverse();
        String ans=sb.toString();
        return ans;

    }
}
