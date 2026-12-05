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
    public ListNode swapNodes(ListNode head, int k) {
        if(head == null || head.next == null){return head;}

        ListNode frist = head;
        for(int i=1; i<k; i++){
            frist = frist.next;
        }

        ListNode run = frist;
        ListNode sec = head;

        while(run.next != null){
            run = run.next;
            sec = sec.next;
        }

        int t = frist.val;
        frist.val = sec.val;
        sec.val = t;
        return head;
    }
}