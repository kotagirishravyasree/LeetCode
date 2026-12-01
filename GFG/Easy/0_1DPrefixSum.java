/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/1-d-prefix-sum/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public ArrayList<Integer> prefSum(int[] arr) {
        // code here
        ArrayList<Integer> prefix=new ArrayList<>();
        prefix.add(arr[0]);
        for(int i=1;i<arr.length;i++)
        {
            prefix.add(prefix.get(i-1)+arr[i]);
        }
        return prefix;
    }
}
