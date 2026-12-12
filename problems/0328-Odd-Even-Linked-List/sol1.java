// ==========================================================
// 328. Odd Even Linked List
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 9%)
// Memory     : 45.9 MB (Beats 51%)
// Link       : https://leetcode.com/problems/odd-even-linked-list/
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
    public ListNode oddEvenList(ListNode head) {
        int len=1;
        ListNode evenmain=new ListNode(10);
        ListNode oddmain=new ListNode(20);
        ListNode even=evenmain;
        ListNode odd=oddmain;
        ListNode temp=head;

        while(temp!=null)
        {
            ListNode curr=new ListNode(temp.val);
            if(len%2==0)
            {
                even.next=curr;
                even=even.next;
                temp=temp.next;
                len++;
            }
            else
            {
                odd.next=curr;
                odd=odd.next;
                temp=temp.next;
                len++;

            }
        }
        odd.next=evenmain.next;
        return oddmain.next;
    }
}