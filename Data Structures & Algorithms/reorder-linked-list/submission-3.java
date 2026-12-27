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

        ListNode s = head;
        ListNode f = head.next;

        while(f.next != null && f.next.next != null)
        {
            s = s.next;
            f = f.next.next;
        }

        ListNode l1 = head;
        ListNode l2 = s.next;

        if(f.next != null)
        {
        l2 = l2.next;
        s.next.next = null;
        }
        else
        s.next = null;


        ListNode prev = null;
        ListNode curr = l2;

        while(curr != null)
        {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        l2 = prev;

        // while(l2 != null)
        // {
        // System.out.print(l2.val + "-->" );
        // l2 = l2.next;
        // }


        while(l2 != null)
        {
            ListNode temp = l1.next;
            l1.next = l2;
            l2 = l2.next;
            l1.next.next = temp;
            l1 = temp;
        }


    }
}
