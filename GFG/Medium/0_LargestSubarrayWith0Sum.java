/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/largest-subarray-with-0-sum/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    int maxLength(int arr[]) {
        // code here
        int prefix=0, ans=0;
        Map<Integer,Integer> mp=new HashMap<>();
        mp.put(0,-1);
        for(int i=0;i<arr.length;i++)
        {
            prefix+=arr[i];
            if(mp.containsKey(prefix))
            {
                int prevIdx=mp.get(prefix);
                ans=Math.max(ans,i-prevIdx);
            }
            else{
                mp.put(prefix,i);
            }
        }
        return ans;
    }
}
