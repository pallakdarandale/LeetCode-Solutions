// ==========================================================
// 148. Sort List
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 11 ms (Beats 35%)
// Memory     : 58.8 MB (Beats 72%)
// Link       : https://leetcode.com/problems/sort-list/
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
    public ListNode merge(ListNode list1,ListNode list2)
    {
        ListNode maindummy=new ListNode(100);
        ListNode dummy=maindummy;
        ListNode temp1=list1;
        ListNode temp2=list2;

        if(temp1==null)
        {
            return list2;
        }
        if(temp2==null)
        {
            return list1;
        }

        while(temp1!=null && temp2!=null)
        {
            if(temp1.val<=temp2.val)
            {
                dummy.next=temp1;
                temp1=temp1.next;
            }
            else
            {
                dummy.next=temp2;
                temp2=temp2.next;
            }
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

        return maindummy.next;
    }
    public ListNode sortList(ListNode head) {
        

        if(head==null || head.next==null)
        {
            return head;
        }
        ListNode first=head;
        ListNode slow=head;
        ListNode fast=head;

        while(fast.next!=null && fast.next.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode second=slow.next;
        slow.next=null;

        first=sortList(first);
        second=sortList(second);

        ListNode ans=merge(first,second);

        return ans;

        
        
    }
}