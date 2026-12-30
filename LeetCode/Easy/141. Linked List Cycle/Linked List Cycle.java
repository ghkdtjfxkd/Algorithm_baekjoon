/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode fix = head;

        while(fix != null) {

            if(fix.next == null) return false;

            ListNode slow = fix.next;
            ListNode fast = fix.next;

            while(slow != null && fast != null) {
                fast = fast.next;
                if(fast == null) return false;
                if(slow == fast) return true;
                
                slow = slow.next;
                fast = fast.next;
            }
            fix = fix.next;
        }

        return false;
    }
}