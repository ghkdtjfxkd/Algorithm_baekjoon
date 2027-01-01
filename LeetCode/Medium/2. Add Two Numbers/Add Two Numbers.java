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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        List<Integer> nodes = new ArrayList<>();

        ListNode cur = l1;
        int len1 = 0;

        while(cur != null) {
            len1++;
            nodes.add(cur.val);
            cur = cur.next;
        }

        cur = l2;

        int idx = 0;
        while (cur != null) {
            if(idx >= nodes.size()) {
                nodes.add(0);
            }
            int num = nodes.get(idx) + cur.val;
            nodes.set(idx, num);
            cur = cur.next;
            idx++;
        }

        for(int i = 0; i < nodes.size() - 1; i++) {
            int n = nodes.get(i);
            if(n > 9) {
                nodes.set(i, n - 10);
                nodes.set(i + 1, nodes.get(i + 1) + 1); 
            }
        }

        if(nodes.getLast() > 9) {
            nodes.set(nodes.size() - 1, nodes.getLast() - 10);
            nodes.add(1);
        }

        ListNode head = new ListNode(nodes.get(0));
        cur = head;
        for(int i = 1; i < nodes.size(); i++) {
            cur.next = new ListNode(nodes.get(i));
            cur = cur.next;
        }

        return head;
    }
}