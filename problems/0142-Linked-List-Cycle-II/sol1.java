// ==========================================================
// 142. Linked List Cycle II
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 46.1 MB (Beats 55%)
// Link       : https://leetcode.com/problems/linked-list-cycle-ii/
// ==========================================================

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        if(head==null || head.next==null) 
        {
            return null;
        }
        ListNode slow=head;
        ListNode fast=head;
        ListNode t=head;

        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;

            if(slow==fast)
            {
                break;
            }
        }

        if(fast!=slow)
        {
            return null;
        }
        else
        {
            while(t!=slow)
            {
                t=t.next;
                slow=slow.next;
            }
        }

        return slow;
    }
}