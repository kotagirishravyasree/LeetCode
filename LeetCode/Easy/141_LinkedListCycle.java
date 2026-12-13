/**
 * Problem Link : https://leetcode.com/problems/linked-list-cycle/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode fast=head;
        ListNode slow=head;
        while(fast!=null && slow!=null)
        {
            fast=fast.next;
            if(fast!=null)
            {
                fast=fast.next;
            }
            slow=slow.next;
            if(fast==slow && (fast!=null || slow!=null))
            {
                return true;
            }
        }
        return false;
        
    }
}
