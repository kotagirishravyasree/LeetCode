/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/mean-of-range-in-array2123/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public ArrayList<Integer> findMean(int[] arr, int[][] queries) {
        // code here
        ArrayList<Integer> list=new ArrayList<>();
        int[] prefix=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            prefix[i]=prefix[i-1]+arr[i];
        }
        for(int i=0;i<queries.length;i++)
        {
           int l=queries[i][0];
           int r=queries[i][1];
           if(l!=0)
           {
               list.add((prefix[r]-prefix[l-1])/(r-l+1));
           }
           else{
               list.add(prefix[r]/(r-l+1));
           }
        }
        return list;
    }
}
