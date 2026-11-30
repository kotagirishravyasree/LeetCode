/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/search-in-a-rotated-array4618/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    int search(int[] arr, int key) {
        int low=0,high=arr.length-1;
                      while(low<=high)
                       {
                           int mid=low+(high-low)/2;
                           if(arr[mid]==key)
                           {
                              return mid;
                           }
                           if (arr[low] == arr[mid] && arr[mid] == arr[high]) {
                               low++;
                               high--;
                           }
                           else if(arr[low]<=arr[mid])
                           {
                               if(arr[low]<=key && key<=arr[mid])
                               {
                                   high=mid-1;
                               }
                               else{
                                   low=mid+1;
                               }
                           }
                           else{
                               if(arr[mid]<=key && key<=arr[high])
                               {
                                   low=mid+1;
                               }
                               else{
                                   high=mid-1;
                               }
                           }
                       }
                       return -1;

    }
}
