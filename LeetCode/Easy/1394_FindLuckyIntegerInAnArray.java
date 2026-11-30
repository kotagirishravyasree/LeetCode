/**
 * Problem Link : https://leetcode.com/problems/find-lucky-integer-in-an-array/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int ans=-1;
        for(int i=0;i<arr.length;i++)
        {
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }
        for(int ele:hm.keySet())
        {
            if(ele==hm.get(ele))
            {
                ans=ele;
            }
        }
        return ans;
    }
}
