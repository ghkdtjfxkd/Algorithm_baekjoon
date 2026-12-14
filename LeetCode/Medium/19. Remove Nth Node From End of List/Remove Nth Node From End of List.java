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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size = 1;
        ListNode cur = head;
        while(cur.next != null) {
            size++;
            cur = cur.next;
        }

        if(size == 1) {
            return null;
        }

        if(size == n) {
            return head.next;
        }
        int prevOrder = size - n - 1;

        ListNode prev = head;
        while(prevOrder > 0) {
            prevOrder--;
            prev = prev.next;
        }
        cur = prev.next;
        prev.next = cur.next;
        cur = null;

        return head;
    }
}