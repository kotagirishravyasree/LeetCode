/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/move-all-zeroes-to-end-of-array0751/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    void pushZerosToEnd(int[] arr) {
      int i=0,j=i+1;
      while(j<arr.length)
      {
          
          if(arr[i]!=0)
          {
             i++;
          }
          else{
              if(arr[j]!=0)
              {
                  int temp=arr[i];
                  arr[i]=arr[j];
                  arr[j]=temp;
                  i++;
              }
          }
          j++;
      }
       
       
    }
}
