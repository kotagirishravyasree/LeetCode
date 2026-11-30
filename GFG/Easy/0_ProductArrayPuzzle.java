/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/product-array-puzzle4525/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public static int[] productExceptSelf(int arr[]) {
        // code here
        int n=arr.length;
                int[] res=new int[n];
                int[] prefix=new int[n];
                int[] suffix=new int[n];
                prefix[0]=arr[0];
                for(int i=1;i<n;i++)
                {
                    prefix[i]=prefix[i-1]*arr[i];
                }
                suffix[n-1]=arr[n-1];
                for(int i=n-2;i>=0;i--)
                {
                    suffix[i]=suffix[i+1]*arr[i];
                }
                res[0]=suffix[1];
                res[n-1]=prefix[n-2];
                for(int i=1;i<n-1;i++)
                {
                    res[i]=suffix[i+1]*prefix[i-1];
                }
                return res;



    }
}

