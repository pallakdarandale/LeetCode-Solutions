// ==========================================================
// 160. Intersection of Two Linked Lists
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 100%)
// Memory     : 51.9 MB (Beats 94%)
// Link       : https://leetcode.com/problems/intersection-of-two-linked-lists/
// ==========================================================

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
       ListNode tempA=headA;
       ListNode tempB=headB;
       ListNode ans;
       int lenA=0;
       int lenB=0;

       while(tempA!=null)
       {
        tempA=tempA.next;
        lenA++;
       }
       while(tempB!=null)
       {
        tempB=tempB.next;
        lenB++;
       }
       int diff=Math.abs(lenA-lenB);

       tempA=headA;
       tempB=headB;

       if(lenA>lenB)
       {
        for(int i=0;i<diff;i++)
        {
            tempA=tempA.next;
        }
       }
       else if(lenB>lenA)
       {
        for(int i=0;i<diff;i++)
        {
            tempB=tempB.next;
        }
       }

       while(tempA!=null && tempB!=null)
       {
        if(tempA==tempB)
        {
            return tempA;
            
        }
        tempA=tempA.next;
        tempB=tempB.next;
       }

       return null;
        
        
    }
}