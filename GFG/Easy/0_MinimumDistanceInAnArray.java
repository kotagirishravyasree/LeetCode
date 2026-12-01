/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/minimum-distance-between-two-numbers/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    int minDist(int arr[], int x, int y) {

        int last = -1;
        int ans = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] == x || arr[i] == y) {

                if(last != -1 && arr[i] != arr[last]) {
                    ans = Math.min(ans, i - last);
                }

                last = i;
            }
        }

        if(ans == Integer.MAX_VALUE) {
            return -1;
        }

        return ans;
    }
}
