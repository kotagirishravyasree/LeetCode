/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/print-n-to-1-without-loop/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    void printNos(int n) {
        if(n==0) return;
        System.out.print(n+" ");
        printNos(n-1);
    }
}
