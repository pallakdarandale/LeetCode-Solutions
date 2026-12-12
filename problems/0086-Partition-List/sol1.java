// ==========================================================
// 86. Partition List
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 43.3 MB (Beats 64%)
// Link       : https://leetcode.com/problems/partition-list/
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
    public ListNode partition(ListNode head, int x) {
        ListNode mainSmall=new ListNode(10);
        ListNode mainLarge=new ListNode(20);
        ListNode smallDummy=mainSmall;
        ListNode largeDummy=mainLarge;
        ListNode temp=head;

        while(temp!=null)
        {
            ListNode newTemp=temp.next;
            temp.next=null;
            if(temp.val<x)
            {
                smallDummy.next=temp;
                smallDummy=smallDummy.next;
            }
            else
            {
                largeDummy.next=temp;
                largeDummy=largeDummy.next;
            }
            temp=newTemp;
        }

        smallDummy.next=mainLarge.next;
        return mainSmall.next;
        
        
    }
}