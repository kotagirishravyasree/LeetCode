/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/check-set-bits5408/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public boolean isBitSet(int n) {
        if(n==0)
        {
            return false;
        }
        boolean bit=true;
        while(n!=0)
        {
            int ld=n%2;
            if(ld==0)
            {
                bit=false;
                break;
            }
            n=n/2;
        }
        return bit;
    }
};
