// ==========================================================
// 206. Reverse Linked List
// Difficulty : Easy
// Language   : Java
// Solution   : #3
// Runtime    : 0 ms (Beats 100%)
// Memory     : 43.8 MB (Beats 45%)
// Link       : https://leetcode.com/problems/reverse-linked-list/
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
    public ListNode reverseList(ListNode head) {
        ListNode current=head;
        ListNode previous=null;
        while(current!=null)
        {
            ListNode future=current.next;
            current.next=previous;
            previous=current;
            current=future;
        }
        return previous;
    }
}