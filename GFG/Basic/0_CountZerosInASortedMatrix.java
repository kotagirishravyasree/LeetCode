/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/count-zeros-in-a-sorted-matrix/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public int countZeros(int[][] mat) {
        int count=0;
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                if(mat[i][j]==0)
                {
                    count++;
                }
            }
        }
        return count;
    }
};
