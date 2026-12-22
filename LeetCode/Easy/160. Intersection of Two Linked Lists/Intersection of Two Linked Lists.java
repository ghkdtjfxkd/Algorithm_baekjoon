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
import java.util.*;
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode curA = headA;
        ListNode curB = headB;
    
        Set<ListNode> set = new HashSet<>();
        while(curA != null) {
            set.add(curA);
            curA = curA.next;
        }

        while(curB != null) {
            if(set.contains(curB)) return curB;
            curB = curB.next;
        }

        return null;
    }
}