/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/toeplitz-matrix/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public boolean isToeplitz(int[][] mat) {
        // code here
                for(int i=0;i<mat.length;i++)
                {
                    for(int j=0;j<mat[0].length;j++)
                    {
                        if(i-1>=0 && i-1<mat.length && j-1>=0 && j-1<mat[0].length)
                        {
                            if(mat[i-1][j-1]!=mat[i][j])
                            {
                               return false;
                            }

                        }
                    }
                }
                return true;
    }
}



