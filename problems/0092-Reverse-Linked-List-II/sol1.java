// ==========================================================
// 92. Reverse Linked List II
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 42.3 MB (Beats 88%)
// Link       : https://leetcode.com/problems/reverse-linked-list-ii/
// ==========================================================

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
    public ListNode reverse(ListNode head)
    {
        ListNode current=head;
        ListNode prev=null;
        while(current!=null)
        {
            ListNode future=current.next;
            current.next=prev;
            prev=current;
            current=future;
        }
        return prev;
    }
    
    
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode before=head;
        ListNode tempR=head;
        ListNode tempL=head;

        if(head==null || right==left || head.next==null)
        {
            return head;
        }

        for(int i=1;i<left;i++)
        {
            tempL=tempL.next;
        }
        for(int i=1;i<right;i++)
        {
            tempR=tempR.next;
        }

        ListNode after=tempR.next;
        tempR.next=null;

        ListNode reversed=reverse(tempL);

        if(left==1)
        {
            head=reversed;

        }
        else
        {
            for(int i=1;i<left-1;i++)
            {
                before=before.next;
            }
            before.next=reversed;
        }
        ListNode temp=reversed;
        while(temp.next!=null)
        {
            temp=temp.next;
        }
        temp.next=after;
        return head;
        
    }
}