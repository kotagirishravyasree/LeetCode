/**
 * Problem Link : https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteMiddle(ListNode head) {
        int index=0;
        Map<Integer,ListNode> hm=new HashMap<>();
        ListNode temp=head;
        while(temp!=null)
        {
            hm.put(index,temp);
            temp=temp.next;
            index++;
        }
        if(hm.size()==1)
        {
            head=null;
            return head;
        }
        if(hm.size()==2)
        {
            head.next=null;
            return head;
        }
        ListNode nodeBefore=hm.get((hm.size()/2)-1);
        ListNode middle=hm.get(hm.size()/2);
        ListNode nodeAfter=hm.get((hm.size()/2)+1);
        nodeBefore.next=nodeAfter;
        return head;

        
    }
}
