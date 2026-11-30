/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/leaders-in-an-array-1587115620/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
            ArrayList<Integer> list = new ArrayList<>();

            int max = arr[arr.length - 1];

            list.add(max);

            for(int i = arr.length - 2; i >= 0; i--) {
                if(arr[i] >= max) {
                    list.add(arr[i]);
                    max = arr[i];
                }
            }

            Collections.reverse(list);

            return list;
        }
}

