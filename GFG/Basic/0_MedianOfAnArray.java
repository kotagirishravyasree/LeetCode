/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/find-the-median0527/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public double findMedian(int[] arr) {
        Arrays.sort(arr);
        double result=0;
        int n=arr.length/2;
        if(arr.length%2!=0)
        {
            result=arr[n];
        }
        else
        {
          result=(arr[n]+arr[n-1])/2.0;  
        }
        return result;
    }
}

