// ==========================================================
// 61. Rotate List
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 43.7 MB (Beats 60%)
// Link       : https://leetcode.com/problems/rotate-list/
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
    public ListNode rotateRight(ListNode head, int k) {
       ListNode temp=head;
       int len=0;

       if(head==null || head.next==null || k==0)
       {
        return head;
       }

       while(temp!=null)
       {
        temp=temp.next;
        len++;
       }

       k=k%len;

       if(k==0)
       {
        return head;
       }
       int x=len-k;
       ListNode y=head;
       for(int i=0;i<x-1;i++)
       {
        y=y.next;
       }

       ListNode newhead=y.next;
       y.next=null;

       ListNode z=newhead;

       while(z.next!=null)
       {
        z=z.next;
       }

       z.next=head;
       head=newhead;

       return head;

       

       

    }
}