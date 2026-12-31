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
        Set<ListNode> nodes = new HashSet<>();

        ListNode cur = headA;
        while(cur != null) {
            nodes.add(cur);
            cur = cur.next;
        }
        cur = headB;
        while(cur != null) {
            if(nodes.contains(cur)) return cur;
            cur = cur.next;
        }

        return null;
    }
}