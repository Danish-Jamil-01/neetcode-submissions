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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        if(head.next == null)
        return head = null;

        ListNode prev = null;
        ListNode curr = head;

        while(curr != null)
        {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        curr = prev;


        if(n == 1)
        {
            curr = curr.next;
        }
        else
        {
        ListNode temp = curr;
        for(int i = 1; i < n; i++)
        {
            prev = temp;
            temp = temp.next;
        }

        // ListNode p = curr;
        // while(p != null)
        // {
        //     System.out.print(p.val+"-->");
        //     p = p.next;
        // }

        prev.next = temp.next;
        }
        prev = null;
        

        while(curr != null)
        {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        curr = prev;

        return curr;
        
        
    }
}
