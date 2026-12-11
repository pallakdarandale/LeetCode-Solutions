// ==========================================================
// 21. Merge Two Sorted Lists
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 43.8 MB (Beats 39%)
// Link       : https://leetcode.com/problems/merge-two-sorted-lists/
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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode tempA=list1;
        ListNode tempB=list2;
        ListNode dummyMain=new ListNode(100);
        ListNode dummy=dummyMain;

        if(list1==null)
        {
            return list2;
        }
        if(list2==null)
        {
            return list1;
        }
        
        

        while(tempA!=null && tempB!=null)
        {
            if(tempA.val<=tempB.val)
            {
                dummy.next=tempA;
                tempA=tempA.next;
            }
            else
            {
                dummy.next=tempB;
                tempB=tempB.next;
            }
            dummy=dummy.next;
        }

        if(tempA==null)
        {
            while(tempB!=null)
            {
                dummy.next=tempB;
                tempB=tempB.next;
                dummy=dummy.next;
            }
        }

        if(tempB==null)
        {
            while(tempA!=null)
            {
                dummy.next=tempA;
                tempA=tempA.next;
                dummy=dummy.next;
            }
        }
        return dummyMain.next;
    }
}