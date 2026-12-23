/**
 * Problem Link : https://leetcode.com/problems/odd-even-linked-list/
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
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        Map<Integer,ListNode> hm1=new LinkedHashMap<>();
        Map<Integer,ListNode> hm2=new LinkedHashMap<>();
        ListNode temp=head;
        int index=0;
        while(temp!=null)
        {
            if(index%2==0)
            {
                hm1.put(index,temp);
            }
            else{
                hm2.put(index,temp);
            }
            temp=temp.next;
            index++;
        }
        head=null;
        head=hm1.get(0);
        temp=head;
        for(int idx:hm1.keySet())
        {
           if(idx==0)
           continue;

           temp.next=hm1.get(idx);
           temp=temp.next;
        }
        for(int idx:hm2.keySet())
        {
            temp.next=hm2.get(idx);
            temp=temp.next;
        }
        temp.next=null;
        return head;
        
        
    }
}
