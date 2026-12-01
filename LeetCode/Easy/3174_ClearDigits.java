/**
 * Problem Link : https://leetcode.com/problems/clear-digits/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public String clearDigits(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            if(Character.isLetter(s.charAt(i)))
            {
                st.push(s.charAt(i));
            }
            else{
                if(!st.isEmpty())
                st.pop();
            }
        }
        while(!st.isEmpty())
        {
            sb.append(st.pop());
        }
        return sb.reverse().toString();

        
    }
}
