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
    private ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode cur = head;
        ListNode prev = null;
        ListNode nxt;
        while (cur != null) {
            nxt = cur.next;
            cur.next = prev;
            prev = cur;
            cur = nxt;
        }

        return prev;
    }

    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode middle = slow.next;
        slow.next = null;
        // now middle points to the middle

        // reverse the right half
        ListNode rev = reverseList(middle);

        //now rev points to the head of reversed list

        // merge lists together

        ListNode h = head;

        ListNode r = rev;
        ListNode l = head.next;
        while (r != null || l != null) {
            if (r != null) {
                h.next = r;
                r = r.next;
                h = h.next;
            }
            h.next = l;
            h = h.next;
            if (l != null) {
                l = l.next;
            }
        }
    }
}
