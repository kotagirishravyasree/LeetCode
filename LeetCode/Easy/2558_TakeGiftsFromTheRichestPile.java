/**
 * Problem Link : https://leetcode.com/problems/take-gifts-from-the-richest-pile/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<gifts.length;i++)
        {
            pq.add(gifts[i]);
        }
        for(int i=1;i<=k;i++)
        {
            int temp=(int)Math.floor(Math.sqrt(pq.poll()));
            pq.add(temp);
        }
        long sum=0;
        while(!pq.isEmpty())
        {
            sum+=pq.poll();
        }
        return sum;
        
    }
}
