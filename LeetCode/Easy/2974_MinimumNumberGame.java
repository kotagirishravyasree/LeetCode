/**
 * Problem Link : https://leetcode.com/problems/minimum-number-game/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int[] numberGame(int[] nums) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int[] ans=new int[nums.length];
        int index=0;
        for(int i=0;i<nums.length;i++)
        {
            pq.add(nums[i]);
        }
        while(!pq.isEmpty())
        {
            int temp1=pq.poll();
            int temp2=pq.poll();
            ans[index++]=temp2;
            ans[index++]=temp1;

        }
        return ans;

    }
}
