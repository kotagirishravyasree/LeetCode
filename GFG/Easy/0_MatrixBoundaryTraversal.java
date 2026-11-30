/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/boundary-traversal-of-matrix-1587115620/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public ArrayList<Integer> boundaryTraversal(int mat[][]) {
        ArrayList<Integer> list=new ArrayList<>();
        int r=mat.length;
        int c=mat[0].length;
        int left=0,right=c-1,top=0,bottom=r-1;
        for(int j=left;j<=right;j++)
        {
            list.add(mat[top][j]);
        }
        top++;
        for(int i=top;i<=bottom;i++)
        {
            list.add(mat[i][right]);
        }
        right--;
        if(top<=bottom){
            for(int j=right;j>=left;j--)
            {
                list.add(mat[bottom][j]);
            }
            bottom--;
        }
        if(left<=right)
        {
            for(int i=bottom;i>=top;i--)
            {
                list.add(mat[i][left]);
            }
            left++;
        }
        return list;
    }
}

