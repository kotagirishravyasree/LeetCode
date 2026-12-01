/**
 * Problem Link : https://leetcode.com/problems/find-target-indices-after-sorting-array/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        List<Integer> list=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==target)
            {
                list.add(i);
            }
            if(nums[i]>target)
            {
                break;
            }
        }
        return list;
        
        
    }
}
