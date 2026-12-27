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

        //find the middle
        while(f != null && f.next != null)
        {
            s = s.next;
            f = f.next.next;
        }

        //seperate into 2 lists
        ListNode l1 = head;
        ListNode l2 = s.next;

        // if(f.next != null)
        // {
        // l2 = l2.next;
        // s.next.next = null;
        // }
        // else
        s.next = null;


        //reverese the 2nd part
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


        //Merge the two parts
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
