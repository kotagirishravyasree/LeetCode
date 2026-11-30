/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/difference-between-highest-and-lowest-occurrence4613/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public int findDiff(int[] arr) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int ele:hm.keySet())
        {
            if(hm.get(ele)>max)
            {
                max=hm.get(ele);
            }
            if(hm.get(ele)<min)
            {
                min=hm.get(ele);
            }
        }
        return max-min;
    }
}
