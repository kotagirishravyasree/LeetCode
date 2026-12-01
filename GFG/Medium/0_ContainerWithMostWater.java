/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/container-with-most-water0535/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int maxWater(int arr[]) {
        int i=0,j=arr.length-1;
        int max=0;
        while(i<j)
        {
            int area=(j-i)*Math.min(arr[i],arr[j]);
            max=Math.max(area,max);
            if(arr[i]<=arr[j])
            {
                i++;
            }
            else{
                j--;
            }
        }
        return max;
    }
}
