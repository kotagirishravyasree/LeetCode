/**
 * Problem Link : https://leetcode.com/problems/unique-number-of-occurrences/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Set<Integer> st=new HashSet<>();
        Map<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }
        for(int ele:hm.keySet())
        {
            int val=hm.get(ele);
            if(st.contains(val))
            {
                return false;
            }
            else{
                st.add(val);
            }
        }
        return true;
        
    }
}
