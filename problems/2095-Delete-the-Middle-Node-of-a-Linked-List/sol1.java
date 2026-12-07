// ==========================================================
// 2095. Delete the Middle Node of a Linked List
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 4 ms (Beats 36%)
// Memory     : 202.2 MB (Beats 32%)
// Link       : https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/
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
    public ListNode deleteMiddle(ListNode head) {
        int len=0;
        

        ListNode temp=head;

        if(head==null || head.next==null)
        {
            return null;
        }

        while(temp!=null)
        {
            temp=temp.next;
            len++;
        }

        int idx=len/2;

        ListNode x=head;

        for(int i=0;i<idx-1;i++)
        {
            x=x.next;
        }
        x.next=x.next.next;

        return head;


        
    }
}