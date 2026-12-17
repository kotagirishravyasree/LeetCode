/**
 * Problem Link : https://leetcode.com/problems/longest-palindrome/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int longestPalindrome(String s) {
        int num=0;
        Map<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            if(Character.isLetter(s.charAt(i))){
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
            }
        }
        boolean one=false;
        for(char ch:hm.keySet())
        {
            int val=hm.get(ch);
            if(val%2==0)
            {
                num+=val;
            }
            else{
                if(val==1 && one==false)
                {
                    num+=1;
                    one=true;
                }
                else{
                   int n=val-1;
                   num+=n;
                   if(val-n==1 && one==false)
                   {
                     num+=1;
                     one=true;
                   }
                }
            }

        }
        return num;
        
    }
}
