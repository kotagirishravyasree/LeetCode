/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/display-longest-name0853/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public String longest(String[] arr) {
        // code here
        String ans="";
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            String s=arr[i];
            if(s.length()>max)
            {
                ans=s;
                max=s.length();
            }
        }
        return ans;
    }
}
