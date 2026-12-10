/**
 * Problem Link : https://leetcode.com/problems/replace-elements-in-an-array/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hm.put(nums[i],i);
        }
        int n=operations.length;
        for(int i=0;i<n;i++)
        {
            int idx=hm.get(operations[i][0]);
            nums[idx]=operations[i][1];
            hm.put(operations[i][1],idx);
        }
        return nums;
        
    }
}
