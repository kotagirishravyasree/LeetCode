/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/sort-a-string2943/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public String sortString(String s) {
        char[] arr=s.toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
}
