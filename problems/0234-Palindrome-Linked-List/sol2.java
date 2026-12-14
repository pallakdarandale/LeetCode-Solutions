// ==========================================================
// 234. Palindrome Linked List
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 8 ms (Beats 20%)
// Memory     : 107.8 MB (Beats 5%)
// Link       : https://leetcode.com/problems/palindrome-linked-list/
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
        ListNode current=head;
        ListNode prev=null;
        while(current!=null)
        {
            ListNode future=current.next;
            current.next=prev;
            prev=current;
            current=future;
        }

        return prev;
    }
    
    public boolean isPalindrome(ListNode head) {
        ListNode temp=head;
        ListNode copyHead=null;
        ListNode move=null;
        boolean ans=true;

        while(temp!=null)
        {
            ListNode newNode=new ListNode(temp.val);
            if(copyHead==null && move==null)
            {
                copyHead=newNode;
                move=newNode;
            }
            else
            {
                move.next=newNode;
                move=newNode;
            }
            temp=temp.next;
        }

        ListNode rev=reverse(copyHead);
        ListNode temp1=head;
        ListNode temp2=rev;

        while(temp1!=null && temp2!=null)
        {
            if(temp1.val!=temp2.val)
            {
                ans=false;
                break;
            }
            temp1=temp1.next;
            temp2=temp2.next;

        }

        return ans;
    }
}