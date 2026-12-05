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
        if(head == null || head.next == null) {return;}

        ListNode sl = head;
        ListNode ft = head;

        while(ft.next != null && ft.next.next != null){
            sl= sl.next;
            ft = ft.next.next;
        }


        ListNode res = sl.next;
        sl.next = null;


        ListNode prev = null;
        while(res != null){
            ListNode next = res.next;
            res.next = prev;
            prev = res;
            res = next;
        }

        res = prev;

        ListNode fst = head;
        while(res != null){
            ListNode temp1 = fst.next;
            ListNode temp2 = res.next;

            fst.next = res;
            res.next = temp1;

            fst = temp1;
            res = temp2;            
        }
    }
}