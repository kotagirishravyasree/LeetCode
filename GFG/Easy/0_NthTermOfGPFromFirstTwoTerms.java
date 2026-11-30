/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/gp-term/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int termOfGP(int a, int b, int n) {
       int r=b/a;
       double ans=a*Math.pow(r,n-1);
       return (int)ans;
    }
}
