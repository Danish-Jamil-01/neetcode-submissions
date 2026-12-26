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
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) 
        return;

        ListNode l = head;
        ListNode r = head;

        while(r.next.next != null)
        r = r.next;

        while(l != r)
        {
            ListNode t = l.next;
            l.next = r.next;
            l.next.next = t;
            l = t;
            r.next = null;
            if(l == r)
            break;
            r=t;

            while(r.next.next != null)
                r = r.next;

            // if()
        }
        
    }
}
