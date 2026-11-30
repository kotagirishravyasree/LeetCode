/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/pangram-checking-1587115620/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public static boolean checkPangram(String s) {
        int[] freq=new int[26];
        for(char ch:s.toLowerCase().toCharArray())
        {
            if(ch>='a'&& ch<='z')
            {
                freq[ch-'a']++;
            }
        }
        for(int val:freq)
        {
            if(val==0)
            {
                return false;
            }
        }
        return true;
    }
}
