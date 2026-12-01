/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/index-of-first-1-in-a-sorted-array-of-0s-and-1s4048/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public int firstIndex(int arr[]) {
       int low=0,high=arr.length-1;
       int ans=-1;
       while(low<=high)
       {
           int mid=(low+high)/2;
           if(arr[mid]==1)
           {
               ans=mid;
               high=mid-1;
           }
           else{
               low=mid+1;
           }
       }
       return ans;
    }
}
