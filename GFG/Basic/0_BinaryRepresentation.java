/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/binary-representation5003/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public String getBinaryRep(int n) {
        String s1="";
        String s2="";
        while(n!=0)
        {
            s1=(n%2)+s1;
            //int ld=n%2;
            //s1=s1+ld;
            n=n/2;
        }
        int num=32-s1.length();
        for(int i=1;i<=num;i++)
        {
            s2=s2+0;
        }
        return s2+s1;
        
    }
}
