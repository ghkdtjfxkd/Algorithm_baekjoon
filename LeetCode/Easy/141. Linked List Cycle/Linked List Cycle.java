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
import java.util.*;

public class Solution {
    public boolean hasCycle(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        ListNode cur = head;
        visited.add(cur);

        while(cur != null) {
            if(visited.contains(cur.next)) return true;
            visited.add(cur);
            cur = cur.next;
        }
        return false;
    }
}