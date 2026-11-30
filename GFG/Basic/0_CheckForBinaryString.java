/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/check-for-binary/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public boolean isBinary(String s) {
        boolean bool=true;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch!='1' && ch!='0')
            {
                bool=false;
                break;
            }
        }
        if(bool)
        return true;
        else
        return false;
    }
}
