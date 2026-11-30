/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/check-perfect-square5253/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public boolean isPerfectSquare(int n) {
        // code here
        long low=0;
               long high=1000;
               while(low<=high)
               {
                   long mid=low+(high-low)/2;
                   long res=mid*mid;
                   if(res==n)
                   {
                       return true;
                   }
                   else if(res<n)
                   {
                       low=mid+1;
                   }
                   else{
                       high=mid-1;
                   }
               }
               return false;

        
    }
}
