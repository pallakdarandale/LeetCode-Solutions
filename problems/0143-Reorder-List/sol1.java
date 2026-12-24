// ==========================================================
// 143. Reorder List
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 95%)
// Memory     : 48.8 MB (Beats 37%)
// Link       : https://leetcode.com/problems/reorder-list/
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
        ListNode previous=null;
        ListNode current=head;
        while(current!=null)
        {
            ListNode future=current.next;
            current.next=previous;
            previous=current;
            current=future;
        }
        return previous;
    }
   
    public void reorderList(ListNode head) {

        ListNode slow=head;
        ListNode fast=head;
        ListNode first=head;

        while(fast.next!=null && fast.next.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode second=slow.next;
        slow.next=null;
        ListNode rev=reverse(second);

        ListNode dummyMain=new ListNode(10);
        ListNode dummy=dummyMain;
        ListNode temp1=first;
        ListNode temp2=rev;

        while(temp1!=null && temp2!=null)
        {
            dummy.next=temp1;
            temp1=temp1.next;
            dummy=dummy.next;
            dummy.next=temp2;
            temp2=temp2.next;
            dummy=dummy.next;
        }

        if(temp1==null)
        {
            while(temp2!=null)
            {
                dummy.next=temp2;
                temp2=temp2.next;
                dummy=dummy.next;
            }
        }

        if(temp2==null)
        {
            while(temp1!=null)
            {
                dummy.next=temp1;
                temp1=temp1.next;
                dummy=dummy.next;
            }
        }

        head=dummyMain.next;
        

    }
}