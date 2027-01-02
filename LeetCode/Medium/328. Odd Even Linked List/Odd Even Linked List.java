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
        int count = 0;
        ListNode cur = head;
        ListNode odd = null;
        ListNode even = null;
        ListNode initEven = null;

        while(cur != null) {
            count++;
            if(count % 2 != 0) {
                if(odd == null) {
                    odd = cur;
                } else {
                    odd.next = cur;
                    odd = cur;
                }
            } else {
                if(even == null) {
                    even = cur;
                    initEven = even;
                } else {
                    even.next = cur;
                    even = cur;
                }
            }
            cur = cur.next;
        }
        if(count == 0) return null;
        
        if(even != null) even.next = null;
        odd.next = initEven;
        
        return head;
    }
}