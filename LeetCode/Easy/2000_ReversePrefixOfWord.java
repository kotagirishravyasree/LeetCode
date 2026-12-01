/**
 * Problem Link : https://leetcode.com/problems/reverse-prefix-of-word/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public String reversePrefix(String word, char ch) {
        int idx=word.indexOf(ch);
        if(idx!=-1)
        {
           StringBuilder sb=new StringBuilder();
           for(int i=0;i<word.length();i++)
           {
              if(i<=idx)
              {
                 sb.append(word.charAt(i));
              }
              else{
                break;
              }
           }
           String subSt=word.substring(idx+1,word.length());
           String ans=sb.reverse().toString()+subSt;

           return ans;

        }
        return word;
        
    }
}
