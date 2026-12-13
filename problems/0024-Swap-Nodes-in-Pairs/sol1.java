// ==========================================================
// 24. Swap Nodes in Pairs
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 42.5 MB (Beats 62%)
// Link       : https://leetcode.com/problems/swap-nodes-in-pairs/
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

    public ListNode swapPairs(ListNode head) {
        int len=1;
        ListNode even=new ListNode(10);
        ListNode odd=new ListNode(20);
        ListNode evenTemp=even;
        ListNode oddTemp=odd;
        ListNode slow=head;
        ListNode fast=head;
        ListNode temp=head;

        while(temp!=null)
        {
            ListNode newTemp=temp.next;
            temp.next=null;
            
            if(len%2==0)
            {
                evenTemp.next=temp;
                evenTemp=evenTemp.next;
                
                len++;
            }
            else
            {
                oddTemp.next=temp;
                oddTemp=oddTemp.next;
                
                len++;
            }
            temp=newTemp;
        }
        even=even.next;
        odd=odd.next;
        ListNode dummyMain=new ListNode(100);
        ListNode dummy=dummyMain;

        ListNode temp1=even;
        ListNode temp2=odd;

        while(temp1!=null && temp2!=null)
        {
            dummy.next=temp1;
            dummy=dummy.next;
            temp1=temp1.next;
            dummy.next=temp2;
            dummy=dummy.next;
            temp2=temp2.next;
        }
        if(temp1==null)
        {
            while(temp2!=null)
            {
                dummy.next=temp2;
                dummy=dummy.next;
                temp2=temp2.next;
            }
        }

        if(temp2==null)
        {
            while(temp1!=null)
            {
                dummy.next=temp1;
                dummy=dummy.next;
                temp1=temp1.next;
            }
        }

        return dummyMain.next;

        
        
    }
}