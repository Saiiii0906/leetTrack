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
        ListNode res = new ListNode(0);
        res.next = head;

        ListNode ft = res;
        ListNode sl = res;

        for(int i=0; i<=n; i++){
            if(ft == null) return head;
            ft = ft.next;
        }

        while(ft != null){
            ft = ft.next;
            sl = sl.next;
        }

        sl.next = sl.next.next;

        return res.next;
    }
}