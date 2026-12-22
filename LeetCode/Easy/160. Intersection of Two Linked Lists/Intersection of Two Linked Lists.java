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


        ListNode curA = headA;
        ListNode curB = headB;

        ListNode initA = headA;
        ListNode initB = headB;
    
        ListNode intersected = null;

        while(curA != null) {

            while(curB != null) {

                if(curB == curA) {
                    intersected = curB;
                    break;
                } 

                curB = curB.next;
            }

            if(intersected != null) {
                break;
            }
            curA = curA.next;
            curB = initB;
        }

        return intersected;
    }
}