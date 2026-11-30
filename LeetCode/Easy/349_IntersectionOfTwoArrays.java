/**
 * Problem Link : https://leetcode.com/problems/intersection-of-two-arrays/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> hm1=new HashMap<>();
        HashMap<Integer,Integer> hm2=new HashMap<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<nums1.length;i++)
        {
            hm1.put(nums1[i],hm1.getOrDefault(nums1[i],0)+1);
        }
        for(int i=0;i<nums2.length;i++)
        {
            hm2.put(nums2[i],hm2.getOrDefault(nums2[i],0)+1);
        }
        for(int ele:hm1.keySet())
        {
            if(hm2.containsKey(ele))
            {
                 list.add(ele);
            }
        }
        int[] arr=list.stream().mapToInt(Integer::intValue).toArray();
        return arr;
        
    }
}
