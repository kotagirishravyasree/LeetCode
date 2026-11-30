/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/find-duplicates-in-an-array/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public ArrayList<Integer> findDuplicates(int[] arr) {
        // code here
        ArrayList<Integer> list=new ArrayList<>();
        Map<Integer,Integer> mp=new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }
        for(int ele:mp.keySet())
        {
            if(mp.get(ele)==2)
            {
                list.add(ele);
            }
        }
        return list;
    }
}
