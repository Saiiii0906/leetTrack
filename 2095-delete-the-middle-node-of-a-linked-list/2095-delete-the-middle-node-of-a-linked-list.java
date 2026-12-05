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
    public ListNode deleteMiddle(ListNode head) {
        if(head == null ||  head.next == null){
            return null;
        }

        ListNode ft = head;
        ListNode sl = head;
        ListNode mid = null;

        while(ft != null && ft.next != null){
            mid = sl;
            sl = sl.next;
            ft = ft.next.next;
        }

        mid.next = sl.next;

        return head;
    }
}