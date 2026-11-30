/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/arithmetic-number2815/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    static int inSequence(int a, int b, int c) {
        int an=0,n=2;
        while(an<b)
        {
            an=a+(n-1)*c;
            n++;
        }
        if(an==b)
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }
}
