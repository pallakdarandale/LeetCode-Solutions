// ==========================================================
// 19. Remove Nth Node From End of List
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 0 ms (Beats 100%)
// Memory     : 42.8 MB (Beats 75%)
// Link       : https://leetcode.com/problems/remove-nth-node-from-end-of-list/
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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        /*int len=0;
        ListNode temp=head;

        if(head==null)
        {
            return null;
        }

        while(temp!=null)
        {
            
            temp=temp.next;
            len++;
            
        }
        int x=len-n;

        if(x==0)
        {
            return head.next;
        }

        temp=head;

        for(int i=0;i<x-1;i++)
        {
            temp=temp.next;
        }
        temp.next=temp.next.next;

        return head;*/

        ListNode slow=head;
        ListNode fast=head;

        if(head==null)
        {
            return null;
        }

        int l=0;

        ListNode temp=head;
        while(temp!=null)
        {
            temp=temp.next;
            l++;
        }

        int x=l-n;

        


        for(int i=0;i<n;i++)
        {
            fast=fast.next;
        }

        if(fast==null)
        {
            return head.next;
        }

        while(fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next;
        }

        slow.next=slow.next.next;
        return head;
        
    }
}