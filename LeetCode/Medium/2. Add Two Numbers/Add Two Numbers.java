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
import java.util.*;

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int[] arr1 = reversed(l1);
        int[] arr2 = reversed(l2);

        int max = Math.max(arr1.length, arr2.length);
        int len1 = arr1.length;
        int len2 = arr2.length;
        
        int[] combined = new int[max + 1];

        for(int i = 0; i < max; i++) {
            if(i <= arr1.length - 1) {
                combined[i] += arr1[i];
            } 

            if(i <= arr2.length - 1) {
                combined[i] += arr2[i];
            }

            if(combined[i] >= 10) {
                combined[i] -= 10;
                combined[i + 1] = 1;
            }
        }

        ListNode head = new ListNode(combined[0]);
        ListNode cur = head;

        int end = max;
        if(combined[max] == 0) {
            end = max - 1;
        }

        for(int i = 1; i <= end; i++) {
            cur.next = new ListNode(combined[i]);
            cur = cur.next;
        }

        return head;
    }

    int[] reversed(ListNode head) {
        int n = 0;
        ListNode cur = head;

        while(cur != null) {
            n++;
            cur = cur.next;
        }

        int[] arr = new int[n];
        cur = head;
        n = 0;

        while(cur != null) {
            arr[n++] = cur.val;
            cur = cur.next;
        }

        return arr;
    }
}