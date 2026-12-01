/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/trapping-rain-water-1587115621/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

class Solution {
    public int maxWater(int arr[]) {
        // code here
                int ans = 0;
        int[] lMax = new int[arr.length];
        int[] rMax = new int[arr.length];

        lMax[0] = 0;
        int leftMax = 0;

        for (int i = 1; i < lMax.length; i++) {
            leftMax = Math.max(leftMax, arr[i - 1]);
            lMax[i] = leftMax;
        }

        rMax[rMax.length - 1] = 0;
        int rightMax = 0;

        for (int i = rMax.length - 2; i >= 0; i--) {
            rightMax = Math.max(rightMax, arr[i + 1]);
            rMax[i] = rightMax;
        }

        for (int i = 0; i < arr.length; i++) {
            ans += Math.max(0, Math.min(lMax[i], rMax[i]) - arr[i]);
        }

        return ans;


       
    }
}

