/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/frequency-of-array-elements-1587115620/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public ArrayList<Integer> frequencyCount(int[] arr) {
        int n=arr.length;
        int[] freq=new int[n];
        for(int val:arr)
        {
            freq[val-1]++;
        }
        ArrayList <Integer> list=new ArrayList<>();
        for(int ele:freq)
        {
            list.add(ele);
        }
        return list;
    }
}

