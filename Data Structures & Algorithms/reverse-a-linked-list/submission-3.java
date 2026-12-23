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
    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null)
        return head;

        if(head.next.next == null)
        {
            ListNode t = head.next;
            t.next = head;
            head.next = null;
            head = t;
            return head;
        }

        ListNode c = head;
        ListNode a = head.next;
        ListNode b = head.next.next;


        while(b != null)
        {
            a.next = c;
            c = a;
            a = b;
            b = b.next;
        }
        a.next = c;
        head.next = null;
        head = a;

        return head;
    }
}
