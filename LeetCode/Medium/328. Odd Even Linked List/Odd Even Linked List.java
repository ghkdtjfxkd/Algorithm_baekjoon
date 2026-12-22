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
        ListNode cur = head;

        if(cur == null || cur.next == null) return head;

        ListNode odd = null;
        ListNode even = null;
        ListNode firstOdd = null;
        ListNode firstEven = null;

        int idx = 0;

        while(cur != null) {
            idx++;
            ListNode tmp = cur.next;

            if(idx % 2 == 0) {
                if(even == null) {
                    even = cur;
                    firstEven = cur;
                }
                even.next = cur;
                even = cur;
            } else {
                if(odd == null) {
                    odd = cur;
                    firstOdd = cur;
                }
                odd.next = cur;
                odd = cur;
            }
            cur = tmp;
        }

        even.next = null;
        odd.next = firstEven;

        return firstOdd;
    }
}