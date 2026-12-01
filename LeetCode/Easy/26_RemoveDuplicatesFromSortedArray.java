/**
 * Problem Link : https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        Map<Integer,Integer> hm=new LinkedHashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        int index=0;
        for(int ele:hm.keySet())
        {
            nums[index++]=ele;
        }
        return hm.size();
        
    }
}
